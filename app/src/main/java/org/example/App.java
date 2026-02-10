package org.example;

public class App {
  public static void main(String[] args) {
    TodoList list = new TodoList();

    list.add("Buy groceries");
    list.add("Finish homework");
    list.add("Clean the kitchen");
    list.add("Call my friend");

    list.complete("Finish homework");

    list.all();
    list.complete();
    list.incomplete();

    list.clear();
    list.all();
  }
}
