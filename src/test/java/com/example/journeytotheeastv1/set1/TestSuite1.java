package com.example.journeytotheeastv1.set1;

import java.util.Comparator;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.PriorityQueue;
import java.util.Set;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

public class TestSuite1 {
  
  @Test
  public void getTopFreqKElem() {
    List<Integer> result = getTopFreqKElem(List.of(3, 1, 3, 2, 1, 2, 3, 4, 5), 3  );
    result.forEach(System.out::println);
  
    Assertions.assertEquals(Set.of(1,2,3), Set.copyOf(result));
  }

  // Get the top K Frequent Element
  private List<Integer> getTopFreqKElem(List<Integer> nums, int k) {
    Map<Integer,Integer> frMap = new HashMap<>();

    // Build the frequency Map
    for(Integer num : nums) frMap.put(num, frMap.getOrDefault(num, 0) + 1);

    // Initialize the MinHeap with Comparator
    PriorityQueue<Map.Entry<Integer,Integer>> minHeap = new PriorityQueue<>(Comparator.comparingInt(Map.Entry::getValue));

    // Maintain a MinHeap of size k
    for(Map.Entry<Integer,Integer> entry : frMap.entrySet()) {
     minHeap.add(entry);
     if(minHeap.size() > k) minHeap.poll(); 
    }

    // Extract the keys from the MinHeap
    return minHeap.stream().map(Map.Entry::getKey).toList();
  }

}
