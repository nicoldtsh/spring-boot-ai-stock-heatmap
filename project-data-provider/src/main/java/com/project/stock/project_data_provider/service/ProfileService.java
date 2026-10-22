package com.project.stock.project_data_provider.service;

import com.project.stock.project_data_provider.dto.ProfileDTO;

public interface ProfileService {
  ProfileDTO getProfile(String symbol);
}
