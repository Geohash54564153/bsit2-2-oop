# LICEO RIDE - Semi-Final Laboratory Exam Answers

Name: Geo Octavian  
Section: BSIT2-2

## Question 1
Why is the list in RideManager typed ArrayList<Ride> and not ArrayList<Jeepney>?

Your answer: This is because ArrayList will allow me to save a mixture of different ride types such as Jeepney, Tricycle and Taxi into a single list.

## Question 2
In showStudentDiscounts(), why must you check instanceof before the cast?

Your answer: Since some rides do not support StudentDiscount, the instanceof check ensures that a ride can be safely cast as StudentDiscount prior to converting it.
