package com.project.stock.project_stock_data.service;

import com.project.stock.project_stock_data.dto.ProfileCacheDTO;

public interface ProfileUpdateService {

    void updateProfile(String symbol);

    void updateAllProfiles();

    ProfileCacheDTO getProfile(String symbol);
}
