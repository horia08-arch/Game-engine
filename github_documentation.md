# CI PIPELINE

A CI (**Continuous Integration**) pipeline __automates__ the process of testing and integrating code.

Let us take a concrete example: Whenever Horia made a pull request from a branch to main, checkstyle linted the code and highlighted any checkstyle errors, checkstyle is done based on the file JGLJ/checkstyle/2IP90.xml.
Horia received an email in the name of Milan that explained which file which line there was some accidentally left out documentation.
![alt text](image-7.png) 
![alt text](reviewdog.png)  

We used github actions (.github/workflows/ci.yml) and we wrote a configuration file that defines the steps and stages of the pipeline using yaml
The pipeline is _triggered_ to do the checks we tell it to whenever we do a pull request and this is very cool!!  
The script checks the project out and then lints it with checkstyle, then comments any checkstyle errors it finds within the pull request

This is the proof of ci pipeline doing its job properly:  
![alt text](image-8.png)

Funny mentality to highlight our work ethic lol:  
![alt text](image-6.png)  
