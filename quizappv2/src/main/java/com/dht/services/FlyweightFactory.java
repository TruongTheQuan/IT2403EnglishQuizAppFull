/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.dht.services;

import java.sql.SQLException;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 *
 * @author admin
 */
public class FlyweightFactory {
    private static final Map<String, List> cacheData = new HashMap<>();
    
    public static <E> List<E> getData(QueryServiceBase s, String key) throws SQLException {
        if (cacheData.containsKey(key) == true)
            return cacheData.get(key);
        else {
            cacheData.put(key, s.list());
        }
        
        return cacheData.get(key);
    }
}
