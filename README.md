# Video game store api


### Features
- Register and log in. Logging in gives you a token that the app uses to know who you are.
- View all categories, one category, or the products in a category.
- Search products and combine filters such as category, price range, and subcategory.
- Admins can add, change, and delete categories and products.

### How to run:
step. 1: download the zip file from GitHub and unzip the file.

step. 2: In MySQL Workbench, run database/create_database_easyshop.sql.

step. 3: open the file in IntelliJ and find then click [ECommerceApplication.java](src/main/java/org/yearup/ECommerceApplication.java) and enter ctrl + R to run the program. 

step. 4: go to the Application link [here](http://localhost:63342/video-game-store-api/video-game-store-web-applications/capstone-client-videogamestore/index.html?_ijt=no6qf50rmt8q2nn3t7evhdnbl3&_ij_reload=RELOAD_ON_SAVE) (it should work from there).


### Screenshots:
- successful run attempt(backend)
![Screenshot-successful-run-attempt.png](images/Screenshot-successful-run-attempt.png)
If you just see these lines and the title text(which isn't shown in this screenshot) then you will know that you ran your code correctly


- successful run attempt(frontend) 
![Screenshot 2026-12-31 at 12.48.55 AM.png](images/Screenshot%202026-12-31%20at%2012.48.55%E2%80%AFAM.png)


- Profile test(succeed)
![Screenshot 2026-12-31 at 1.00.25 AM.png](images/Screenshot%202026-12-31%20at%201.00.25%E2%80%AFAM.png)


- Categories test(succeed)
![Screenshot 2026-12-31 at 12.58.27 AM.png](images/Screenshot%202026-12-31%20at%2012.58.27%E2%80%AFAM.png)


- setup test(succeed)
![Screenshot 2026-12-31 at 12.58.58 AM.png](images/Screenshot%202026-12-31%20at%2012.58.58%E2%80%AFAM.png)


- bug fix test(succeed)
![Screenshot 2026-12-31 at 12.59.49 AM.png](images/Screenshot%202026-12-31%20at%2012.59.49%E2%80%AFAM.png)
### Additional Details:
#### interesting code:
location: [ProfileController.java](src/main/java/org/yearup/controllers/ProfileController.java) on lines 32-39
```java
    @PutMapping("")
    @PreAuthorize("hasRole('ROLE_USER')")
    public Profile updateProduct( @RequestBody Profile product) {
        if (profileService.getById(1) == null) throw new ResponseStatusException(HttpStatus.NOT_FOUND);
        return profileService.update(1, product);
    }
```
