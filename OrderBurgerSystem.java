import javafx.application.Application;
import javafx.scene.Scene;
import javafx.stage.Stage;
import javafx.scene.control.*;
import javafx.scene.layout.*;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import java.util.ArrayList;




public class OrderBurgerSystem extends Application{
	
	private ListView selectBurger;
	private ListView ingredientChoice;
	private ListView ingredientList;
	private TextField quantityField;
	private TextArea summaryArea;
	private Label feedbackLabel;
	private Burger burger;
	private boolean burgerSelected = false;
	private ArrayList availableIngredients;
	
	
	
	
	
		@Override
		
		public void start(Stage stage){
			availableIngredients = createAvailableIngredients();
			selectBurger = new ListView();
			selectBurger.getItems().addAll("Beef Burger", "Chicken Burger", "Fish Burger");
			selectBurger.setPrefHeight(95);
			selectBurger.setOnMouseClicked(e ->{
				if (selectBurger.getSelectionModel().isEmpty() == true) {
					return;
				}
				
				
				
				String selectedName = (String) selectBurger.getSelectionModel().getSelectedItem();
				burger = createBurger(selectedName);
				burgerSelected = true;
				updateIngredientList();
				summaryArea.clear();
				feedbackLabel.setText("Burger selected");
			});
			
			
			
			ingredientList = new ListView();
			ingredientList.setPrefHeight(120);


			ingredientChoice = new ListView();
			ingredientChoice.setPrefHeight(120);
			
			
			Button addButton = new Button("Add Ingredient");
			Button removeButton = new Button("Remove Ingredient");
			
			
			addButton.setOnAction(e -> addIngredient());
			removeButton.setOnAction(e -> removeIngredient());
			
			
			quantityField = new TextField();
			quantityField.setPromptText("Enter quantity (1-5)");
			
			
			Button calculateButton = new Button("Calculate Order");
			Button clearButton = new Button("Clear Order");
			
			
			calculateButton.setOnAction(e -> calculateOrder());
			clearButton.setOnAction(e -> clearOrder());
			
			
			summaryArea = new TextArea();
			summaryArea.setEditable(false);
			
			
			feedbackLabel = new Label("Please select a burger");
			
			
			HBox btBox1 = new HBox(10);
			btBox1.getChildren().addAll(addButton, removeButton);
			
			
			HBox btBox2 = new HBox(10);
			btBox2.getChildren().addAll(calculateButton, clearButton);
			
			
			VBox root = new VBox(10);
			root.setPadding(new Insets(15));
			root.setAlignment(Pos.TOP_CENTER);
			
			
			root.getChildren().addAll(
				new Label("Select Burger"),
				selectBurger,
				new Label("Current Ingredients"),
				ingredientList,
				new Label("Available Ingredients"),
				ingredientChoice,
				btBox1,
				new Label("Quantity (1-5)"),
				quantityField,
				btBox2,
				new Label("Order Summary"),
				summaryArea,
				feedbackLabel);
				
				
				Scene scene = new Scene(root, 400, 750);
				stage.setTitle("Order Burger System");
				stage.setScene(scene);
				stage.show();
		}
		
		
			private ArrayList createAvailableIngredients(){ 
				ArrayList list = new ArrayList();
				list.add(new Ingredient("Tomato", 0.50, 10, "Vegetable", false));
				list.add(new Ingredient("Cheese", 1.00, 80, "Dairy", false));
				list.add(new Ingredient("Mayonnaise", 0.50, 15, "Sauce", false));
				return list;
			}
				
				
			private Burger createBurger(String name){
				Burger burger = new Burger(name);
				Ingredient bun = new Ingredient("Burger Bun", 1.00, 150, "Bun", true);
					
				if (name.equals("Chicken Burger")){
					burger.addIngredient(bun);
					burger.addIngredient(new Ingredient("Chicken Patty", 3.50, 220, "Patty", true));
					burger.addIngredient(new Ingredient("Lettuce", 0.50, 5, "Vegetable", false));
				} else if(name.equals("Fish Burger")){
					burger.addIngredient(bun);
					burger.addIngredient(new Ingredient("Fish Patty", 3.80, 200, "Patty", true));
					burger.addIngredient(new Ingredient("Lettuce", 0.50, 5, "Vegetable", false));
				} else{
					burger.addIngredient(bun);
					burger.addIngredient(new Ingredient("Beef Patty", 3.80, 200, "Patty", true));
					burger.addIngredient(new Ingredient("Lettuce", 0.50, 5, "Vegetable", false));
				}
				return burger;
			}
					
					
					
					
					
					
					
			private void updateIngredientList(){
				ingredientList.getItems().clear();
				ingredientChoice.getItems().clear();
						
				if (burgerSelected == false){
					return;
				}
						
						
				for (int i = 0; i < burger.getIngredients().size(); i++){
					Ingredient ingd = (Ingredient) burger.getIngredients().get(i);
					ingredientList.getItems().add(ingd.getName());
				}
				
						
				for (int i = 0; i < availableIngredients.size(); i++){
					Ingredient ingd = (Ingredient) availableIngredients.get(i);
					if (burger.containsIngredient(ingd.getName()) == false){
						ingredientChoice.getItems().add(ingd);
					}
				}
			}
			
					
			private void addIngredient(){
				if (burgerSelected == false){
					feedbackLabel.setText("Please select a burger first");
					return;
				}
				
				
				if (ingredientChoice.getSelectionModel().isEmpty() == true){
					feedbackLabel.setText("Please select ingredient");
					return;
				}
						
						
				Ingredient selected = (Ingredient) ingredientChoice.getSelectionModel().getSelectedItem();
				burger.addIngredient(selected);
				updateIngredientList();
				feedbackLabel.setText(selected.getName() + " added successfully");
			}
					
					
					
					
					
					
			private void removeIngredient(){
				if (burgerSelected == false){
					feedbackLabel.setText("Please select a burger first");
					return;
				}
				
				
				if (ingredientList.getSelectionModel().isEmpty() == true){
					feedbackLabel.setText("Please select an ingredient to remove");
					return;
				}
				
						
				String selectedName = (String) ingredientList.getSelectionModel().getSelectedItem();
						
						
				for (int i = 0; i < burger.getIngredients().size(); i++){
					Ingredient ingd = (Ingredient) burger.getIngredients().get(i);
					if (ingd.getName().equalsIgnoreCase(selectedName)){
						if (ingd.isRequired()){
							feedbackLabel.setText("This ingredients can not be removed");
							return;
						}
						
						burger.removeIngredient(ingd);
						updateIngredientList();
						feedbackLabel.setText(selectedName + " removed");
						return;
					}
				}
			}
						
			private void calculateOrder(){
				if (burgerSelected == false){
					feedbackLabel.setText("Please select a burger first");
					return;
				}
							
				
							
				try{
					int quantity = Integer.parseInt(quantityField.getText().trim());
					if (quantity == 1 || quantity == 2 || quantity == 3 || quantity == 4 || quantity == 5){
						double unitPrice = burger.calculatePrice();
						double unitCalories = burger.calculateCalories();
						double totalPrice = unitPrice * quantity;
						double totalCalories = unitCalories * quantity;
									
						summaryArea.setText(
							"Burger: " +
							burger.getBurgerName() + "\n" +
							"Ingredients:\n" +
							burger.getBurgerInfo() +
							"Quantity:\n " +
							quantity + "\n" +
							String.format("Unit Price: RM %.2f\n", unitPrice) +
							String.format("Total Price: RM %.2f\n", totalPrice) +
							String.format("Total Calories: %.0f kcal", totalCalories));
										
						feedbackLabel.setText("Order calculated");
					} else{ 
						feedbackLabel.setText("Quantity must be between 1 and 5");
					}
				}
				
				
				
				
				
				catch (NumberFormatException ex) {
					feedbackLabel.setText("Invalid quantity. Please enter a number");
				}
			}
			
			
			
			
			
							
			private void clearOrder() {
				selectBurger.getSelectionModel().clearSelection();
				ingredientChoice.getItems().clear();
				ingredientList.getItems().clear();
				quantityField.clear();
				summaryArea.clear();
				burgerSelected = false;
				feedbackLabel.setText("Order cleared successfully");
			}
							
							
							
							
			public static void main(String[] args) {
				launch(args);
			}
}
