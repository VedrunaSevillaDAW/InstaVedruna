package com.vedruna.story_service.scripts;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.Statement;

public class UpdateStories {
    public static void main(String[] args) {
        String url = "jdbc:mysql://localhost:3306/instavedruna?useSSL=false&allowPublicKeyRetrieval=true";
        String user = "root";
        String password = "root";

        String[] sampleImages = {
            "https://images.unsplash.com/photo-1522202176988-66273c2fd55f?auto=format&fit=crop&q=80&w=1000",
            "https://images.unsplash.com/photo-1543269865-cbf427effbad?auto=format&fit=crop&q=80&w=1000",
            "https://images.unsplash.com/photo-1510519138101-570e1dce279b?auto=format&fit=crop&q=80&w=1000",
            "https://images.unsplash.com/photo-1523240795612-9a054b0db644?auto=format&fit=crop&q=80&w=1000"
        };

        try (Connection conn = DriverManager.getConnection(url, user, password)) {
            System.out.println("Connection successful!");

            // Check if historias exist
            Statement stmt = conn.createStatement();
            ResultSet rs = stmt.executeQuery("SELECT count(*) FROM historias");
            rs.next();
            int historiasCount = rs.getInt(1);

            if (historiasCount == 0) {
                System.out.println("No historias found. Inserting example stories...");
                
                String insertHistoria = "INSERT INTO historias (user_id, created_at) VALUES (?, NOW())";
                String insertImagen = "INSERT INTO historias_imagenes (historia_id, image_url, created_at) VALUES (?, ?, NOW())";
                
                try (PreparedStatement pstH = conn.prepareStatement(insertHistoria, Statement.RETURN_GENERATED_KEYS);
                     PreparedStatement pstI = conn.prepareStatement(insertImagen)) {
                    
                    for (int i = 1; i <= 3; i++) {
                        // For simplicity, assigning all example stories to user_id = '1'
                        pstH.setString(1, "1");
                        pstH.executeUpdate();
                        
                        ResultSet genKeys = pstH.getGeneratedKeys();
                        if (genKeys.next()) {
                            long historiaId = genKeys.getLong(1);
                            
                            // Insert 1-2 images per story
                            int numImages = (i % 2 == 0) ? 2 : 1;
                            for (int j = 0; j < numImages; j++) {
                                String imgUrl = sampleImages[(i + j) % sampleImages.length];
                                pstI.setLong(1, historiaId);
                                pstI.setString(2, imgUrl);
                                pstI.executeUpdate();
                            }
                        }
                    }
                }
                System.out.println("Successfully inserted 3 example stories with images.");
            } else {
                System.out.println("Historias already exist (" + historiasCount + "). Updating image URLs...");
                // Just update existing images with nice sample images
                ResultSet rsImg = stmt.executeQuery("SELECT id FROM historias_imagenes");
                String updateImg = "UPDATE historias_imagenes SET image_url = ? WHERE id = ?";
                int idx = 0;
                try (PreparedStatement pstUpdate = conn.prepareStatement(updateImg)) {
                    int updated = 0;
                    while (rsImg.next()) {
                        long imgId = rsImg.getLong(1);
                        pstUpdate.setString(1, sampleImages[idx % sampleImages.length]);
                        pstUpdate.setLong(2, imgId);
                        pstUpdate.executeUpdate();
                        idx++;
                        updated++;
                    }
                    System.out.println("Updated " + updated + " existing story images.");
                }
                
                // If there are historias but NO images, insert images for them
                if (idx == 0) {
                    System.out.println("No images found for existing stories. Inserting images...");
                    ResultSet rsH = stmt.executeQuery("SELECT id FROM historias");
                    String insertImagen = "INSERT INTO historias_imagenes (historia_id, image_url, created_at) VALUES (?, ?, NOW())";
                    try (PreparedStatement pstI = conn.prepareStatement(insertImagen)) {
                        int imgIdx = 0;
                        while (rsH.next()) {
                            long hId = rsH.getLong(1);
                            pstI.setLong(1, hId);
                            pstI.setString(2, sampleImages[imgIdx % sampleImages.length]);
                            pstI.executeUpdate();
                            imgIdx++;
                        }
                        System.out.println("Inserted " + imgIdx + " images for existing stories.");
                    }
                }
            }
            
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
