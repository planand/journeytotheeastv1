package com.example.journeytotheeastv1.service;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import software.amazon.awssdk.services.cloudformation.CloudFormationClient;
import software.amazon.awssdk.services.cloudformation.model.ListStacksRequest;
import software.amazon.awssdk.services.cloudformation.model.ListStacksResponse;

@Service
public class CloudFormationService {

  private static final Logger LOGGER = LoggerFactory.getLogger(CloudFormationService.class);

  @Autowired
  private CloudFormationClient cloudFormationClient;

  public void testConnection() {
    try {
      LOGGER.info("Testing CloudFormation client connection...");
      ListStacksRequest request = ListStacksRequest.builder().build();
      ListStacksResponse response = cloudFormationClient.listStacks(request);
      LOGGER.info("Successfully connected to AWS CloudFormation. Found {} stacks.",
          response.stackSummaries().size());
    } catch (Exception e) {
      LOGGER.error("Failed to connect to AWS CloudFormation: {}", e.getMessage());
      throw new RuntimeException("CloudFormation client connection failed", e);
    }
  }
}