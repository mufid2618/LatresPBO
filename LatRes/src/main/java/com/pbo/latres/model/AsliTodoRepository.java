/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.pbo.latres.model;

import com.pbo.latres.config.Database;
import com.pbo.latres.dto.InsertTodoDTO;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class AsliTodoRepository implements TodoRepository {

    @Override
    public List<TodoTask> getAll() {
        List<TodoTask> list = new ArrayList<>();
        String sql = "SELECT * FROM todos";
        try (Connection conn = Database.getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {
            
            while (rs.next()) {
                list.add(new TodoTask(
                    rs.getInt("id"),
                    rs.getString("title"),
                    rs.getString("status")
                ));
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return list;
    }

    @Override
    public TodoTask getById(int id) {
        String sql = "SELECT * FROM todos WHERE id = ?";
        try (Connection conn = Database.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            
            pstmt.setInt(1, id);
            try (ResultSet rs = pstmt.executeQuery()) {
                if (rs.next()) {
                    return new TodoTask(
                        rs.getInt("id"),
                        rs.getString("title"),
                        rs.getString("status")
                    );
                }
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return null;
    }

    @Override
    public Boolean insert(InsertTodoDTO insertTodoDTO) {
        String sql = "INSERT INTO todos (title, status) VALUES (?, ?)";
        try (Connection conn = Database.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            
            pstmt.setString(1, insertTodoDTO.getTitle());
            pstmt.setString(2, insertTodoDTO.getStatus());
            
            int rows = pstmt.executeUpdate();
            return rows > 0;
        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }

    @Override
    public Boolean update(TodoTask todoTask) {
        String sql = "UPDATE todos SET title = ?, status = ? WHERE id = ?";
        try (Connection conn = Database.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            
            pstmt.setString(1, todoTask.getTitle());
            pstmt.setString(2, todoTask.getStatus());
            pstmt.setInt(3, todoTask.getId());
            
            int rows = pstmt.executeUpdate();
            return rows > 0;
        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }

    @Override
    public Boolean deleteById(int id) {
        String sql = "DELETE FROM todos WHERE id = ?";
        try (Connection conn = Database.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            
            pstmt.setInt(1, id);
            
            int rows = pstmt.executeUpdate();
            return rows > 0;
        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }
}
