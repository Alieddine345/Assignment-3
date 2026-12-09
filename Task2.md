# Task 2 - Model-View-Controller

## 2.1 Deviations from the original MVC design
### Controller

The controller was too smart because it contained
too much simulation logic, such as moving cars,
detecting wall collisions and managing the list
of cars. These responsibilities should belong to
the model. The controller should be thinner and
mainly handle user input and delegate operations
to the model.
### Model
The model was not smart enough because it only managed the behaviour of individual cars rather than the overall simulation. Responsibilities such as managing the list of cars and detecting wall collisions were handled by the controller instead. The model should be smarter and contain the simulation logic, allowing the controller to focus on handling user input.

### View
The view was too dependent on specific car models. DrawPanel contained separate images, positions and methods for Volvo and Saab. Adding a new car type would require modifying the existing drawing code. The view should be more generic and only focus on displaying information from the model without needing to know the specific type of car.

### Application
The application directly accessed the controller's list of cars, which weakened encapsulation. The application should mainly be responsible for creating objects, connecting the model, view and controller, and starting the program. It should not directly access or manage the internal attributes of other classes.

## 2.2 Improvements from Assignment 2
The proposed design introduced a World class, which took responsibility for managing cars, movement and wall collisions. This made the model smarter and reduced the responsibilities of the controller.

The CarDisplay interface reduced coupling between the controller and the view by preventing the controller from directly accessing DrawPanel.

The ImageLoader class separated image loading from drawing, while the generalised drawing logic allowed the view to display different cars without having separate methods for each car type.

Encapsulation was also improved by allowing the application to add cars through the World class instead of directly accessing the controller's list.

Remaining problems

The controller is still responsible for looping through the cars when performing operations such as accelerating, braking, turning and activating turbo. These responsibilities could be moved into the World class to make the controller thinner.

The controller is also still responsible for manually updating the view whenever the simulation changes. This creates an unnecessary dependency that could be reduced by allowing the model to notify the view when its state changes.
## 2.3 Proposed MVC design
To improve the MVC design further, the remaining simulation operations should be moved from CarController to World. World should be responsible for accelerating, braking, turning and controlling the engines and turbo functionality of the cars. The controller should only handle user input and delegate these operations to the model.

The model should also be able to notify registered views whenever its state changes, instead of requiring the controller to manually update the view. This would reduce coupling and make it easier to introduce additional views without modifying the controller.

CarApplication should remain responsible for creating the objects, connecting the model, view and controller, and starting the simulation.

These changes would result in a smarter model, a thinner controller, better separation of responsibilities and lower coupling between the components.