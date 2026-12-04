package gui;

import model.DepartmentModel;

public class CreateEntryController             // Jeg har sat den op ligesom i company eksemplet
{
  private ViewHandler viewHandler;
  private DepartmentModel model;

  public void init(ViewHandler viewHandler, DepartmentModel model) {
    this.viewHandler = viewHandler;
    this.model = model;
  }
}