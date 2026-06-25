SET SERVEROUTPUT ON;

/*
Assumptions:
1. CUSTOMERS table has:
   - CUSTOMER_ID
   - CUSTOMER_NAME
   - AGE
   - BALANCE
   - ISVIP   -- assumed to be VARCHAR2(5), storing 'TRUE' or 'FALSE'

2. LOANS table has:
   - LOAN_ID
   - CUSTOMER_ID
   - INTEREST_RATE
   - DUE_DATE

Adjust column names if your schema uses different ones.
*/

/* Scenario 1:
   Apply a 1% discount to loan interest rates for customers above 60 years old.
*/
BEGIN
    FOR customer_record IN (
        SELECT customer_id
        FROM customers
        WHERE age > 60
    ) LOOP
        UPDATE loans
        SET interest_rate = interest_rate - 1
        WHERE customer_id = customer_record.customer_id;
    END LOOP;

    COMMIT;
    DBMS_OUTPUT.PUT_LINE('Scenario 1 complete: discount applied to eligible customers.');
END;
/

/* Scenario 2:
   Set IsVIP to TRUE for customers whose balance is greater than 10,000.
*/
BEGIN
    FOR customer_record IN (
        SELECT customer_id
        FROM customers
        WHERE balance > 10000
    ) LOOP
        UPDATE customers
        SET isvip = 'TRUE'
        WHERE customer_id = customer_record.customer_id;
    END LOOP;

    COMMIT;
    DBMS_OUTPUT.PUT_LINE('Scenario 2 complete: VIP flag updated for eligible customers.');
END;
/

/* Scenario 3:
   Print reminder messages for loans due within the next 30 days.
*/
BEGIN
    FOR loan_record IN (
        SELECT c.customer_name,
               l.loan_id,
               l.due_date
        FROM customers c
        JOIN loans l
          ON c.customer_id = l.customer_id
        WHERE l.due_date BETWEEN TRUNC(SYSDATE) AND TRUNC(SYSDATE) + 30
    ) LOOP
        DBMS_OUTPUT.PUT_LINE(
            'Reminder: Loan '
            || loan_record.loan_id
            || ' for customer '
            || loan_record.customer_name
            || ' is due on '
            || TO_CHAR(loan_record.due_date, 'DD-MON-YYYY')
        );
    END LOOP;
END;
/
