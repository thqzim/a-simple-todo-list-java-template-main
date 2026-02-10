package org.example;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;
import org.junit.jupiter.api.Test;

class AppTest {
  @Test
  void zero_emptyList() {
     TodoList list = new TodoList();
     assertEquals(0, list.size());
  }
  
  @Test
  void one_addSingleTask() {
      TodoList list = new TodoList();
      list.add("Buy milk");
      assertTrue(list.contains("Buy milk"));
      assertFalse(list.isDone("Buy milk"));
  }

  @Test
  void many_addMultipleTasks() {
      TodoList list = new TodoList();
      list.add("A");
      list.add("B");
      list.add("C");
      assertEquals(3, list.size());
  }

  @Test
  void boundaries_emptyString() {
      TodoList list = new TodoList();
      list.add("");
      assertEquals(0, list.size());
  }

  @Test
  void boundaries_nullInput() {
      TodoList list = new TodoList();
      list.add(null);
      assertEquals(0, list.size());
  }

  @Test
  void interfaces_completeMarksTaskDone() {
      TodoList list = new TodoList();
      list.add("Study");
      list.complete("Study");
      assertTrue(list.isDone("Study"));
  }

  @Test
  void exceptions_completeNonexistentTask() {
      TodoList list = new TodoList();
      list.add("A");
      list.complete("B");
      assertFalse(list.isDone("A"));
  }

  @Test
  void simple_addThenComplete() {
      TodoList list = new TodoList();
      list.add("Walk dog");
      list.complete("Walk dog");
      assertTrue(list.isDone("Walk dog"));
  }

  @Test
  void clear_removesAllTasks() {
      TodoList list = new TodoList();
      list.add("A");
      list.add("B");
      list.clear();
      assertEquals(0, list.size());
  }
}
