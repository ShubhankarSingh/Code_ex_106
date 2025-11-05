### Expeted Result:

'''
*** Employee Map ***
320 -> Employee{id=320, firstName='Frodo', lastName='Baggins', salary=30000.0, managerId=315}
305 -> Employee{id=305, firstName='Brett', lastName='Hardleaf', salary=34000.0, managerId=300}
325 -> Employee{id=325, firstName='Sam', lastName='Gamgee', salary=31000.0, managerId=310}
310 -> Employee{id=310, firstName='Saul', lastName='Goodman', salary=32000.0, managerId=305}
330 -> Employee{id=330, firstName='Rahul', lastName='Modi', salary=55000.0, managerId=125}
123 -> Employee{id=123, firstName='Joe', lastName='Doe', salary=60000.0, managerId=null}
315 -> Employee{id=315, firstName='Peter', lastName='Parker', salary=60000.0, managerId=310}
124 -> Employee{id=124, firstName='Martin', lastName='Chekov', salary=45000.0, managerId=123}
300 -> Employee{id=300, firstName='Alice', lastName='Hasacat', salary=50000.0, managerId=124}
125 -> Employee{id=125, firstName='Bob', lastName='Ronstad', salary=47000.0, managerId=123}

 *** Manager to Subordinates Map ***
Manager ID: 305
   Employee{id=310, firstName='Saul', lastName='Goodman', salary=32000.0, managerId=305}
Manager ID: 310
   Employee{id=315, firstName='Peter', lastName='Parker', salary=60000.0, managerId=310}
   Employee{id=325, firstName='Sam', lastName='Gamgee', salary=31000.0, managerId=310}
Manager ID: 315
   Employee{id=320, firstName='Frodo', lastName='Baggins', salary=30000.0, managerId=315}
Manager ID: 123
   Employee{id=124, firstName='Martin', lastName='Chekov', salary=45000.0, managerId=123}
   Employee{id=125, firstName='Bob', lastName='Ronstad', salary=47000.0, managerId=123}
Manager ID: 300
   Employee{id=305, firstName='Brett', lastName='Hardleaf', salary=34000.0, managerId=300}
Manager ID: 124
   Employee{id=300, firstName='Alice', lastName='Hasacat', salary=50000.0, managerId=124}
Manager ID: 125
   Employee{id=330, firstName='Rahul', lastName='Modi', salary=55000.0, managerId=125}
**************************

---- Salary  ----
Brett Hardleaf earns 4400.00 less than required (avg subordinates = 32000.00)
Saul Goodman earns 22600.00 less than required (avg subordinates = 45500.00)
Peter Parker earns 18000.00 more than allowed (avg subordinates = 30000.00)
Alice Hasacat earns 2400.00 more than allowed (avg subordinates = 34000.00)
Martin Chekov earns 15000.00 less than required (avg subordinates = 50000.00)
Bob Ronstad earns 19000.00 less than required (avg subordinates = 55000.00)

---- Reporting Line ----
Frodo Baggins has a reporting line which is too long (total: 6)
Brett Hardleaf has a reporting line which is too long (total: 3)
Sam Gamgee has a reporting line which is too long (total: 5)
Saul Goodman has a reporting line which is too long (total: 4)
Peter Parker has a reporting line which is too long (total: 5)

Process finished with exit code 0
'''
