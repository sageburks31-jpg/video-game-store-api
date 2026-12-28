# Video game store api

### About:

### How to:
step. 1: download the zip file from GitHub and unzip the file.

step. 1.5: do this step only if you intend to use a different localhost:
- go to [application.properties](src/main/resources/application.properties) and on the line 2 top down, only change the text that says "localhost:3306"(which is the default for the mysql database) to your host.

step. 2: open the file in IntelliJ and click [ECommerceApplication.java](src/main/java/org/yearup/ECommerceApplication.java) and enter ctrl + R to run the program. 

step. 3: go to the Application link [here](http://localhost:63342/video-game-store-api/video-game-store-web-applications/capstone-client-videogamestore/index.html?_ijt=no6qf50rmt8q2nn3t7evhdnbl3&_ij_reload=RELOAD_ON_SAVE) (it should work from there).


### Screenshots:
- successful run attempt
![Screenshot-successful-run-attempt.png](Screenshot-successful-run-attempt.png)
If you just see these lines and the title text(which isn't shown in this screenshot) then you will know that you ran your code correctly


### Additional Details:
#### interesting code that I found:
location: [AuthenticationController.java](src/main/java/org/yearup/controllers/AuthenticationController.java) on lines 44-66
```java
    @RequestMapping(value = "/login", method = RequestMethod.POST)
    public ResponseEntity<LoginResponseDto> login(@Valid @RequestBody LoginDto loginDto) {
        try
        {
            UsernamePasswordAuthenticationToken authenticationToken =
                    new UsernamePasswordAuthenticationToken(loginDto.getUsername(), loginDto.getPassword());

            Authentication authentication = authenticationManager.authenticate(authenticationToken);
            SecurityContextHolder.getContext().setAuthentication(authentication);
            String jwt = tokenProvider.createToken(authentication, false);

            User user = userService.getByUserName(loginDto.getUsername());

            HttpHeaders httpHeaders = new HttpHeaders();
            httpHeaders.add(JWTFilter.AUTHORIZATION_HEADER, "Bearer " + jwt);
            return new ResponseEntity<>(new LoginResponseDto(jwt, user), httpHeaders, HttpStatus.OK);
        }
        catch (AuthenticationException e)
        {
            // bad username/password -> 401 (not a 500)
            throw new ResponseStatusException(HttpStatus.UNAUTHORIZED, "Invalid username or password.");
        }
    }
```
