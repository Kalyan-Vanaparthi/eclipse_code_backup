
Feature: Get Method test from ReqRes Web Service
Scenario: Test the Get method service from reqres web serivce
 
Given The ReqRes API URI for Get method "https://reqres.in/api/users?page=2"
When The ReqRes info Get in Json format
Then The Response code is returned as to be 200