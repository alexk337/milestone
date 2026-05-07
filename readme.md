# Galactic Cargo Bay
Your task is to design a cargo management system for a spaceship operating in a vast galactic trade network.
## The Cargo Bay
* Contains storage units.
* Has an internal monitoring system.
* The monitoring system activates when the cargo bay doors are open, providing a detailed scan, and deactivates when closed.
* Option1: Reports the percentage of unused capacity in the cargo bay.
* Option2: Lists all hazardous materials present in the cargo bay.
* Requirement: Implement both Option 1 and Option 2 features.
* Testing: Include unit tests for the business logic of both options (at least 1 test for Option 1 and 1 test for Option 2).
## Storage Unit
* Keeps a record of all the cargo stored within it.
* Has maximum capacity
* Can have different security classifications.
* Can hold different types of cargo (dependent on the security classification).
## Security Classifications
* Secure (can hold standard and valuable cargo).
* Biohazard (can hold only biohazardous materials).
* Cryogenic (can hold only cryogenic materials).
## Cargo
* Has a designation (name).
* Has a type.
* Has a volume (small, medium, or large).
* Stores whether it is classified as hazardous or not.
## Cargo Types
* standard (not hazardous)
* valuable (not hazardous)
* biohazardous (hazardous)
* cryogenic (not hazardous)