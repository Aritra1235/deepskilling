SET SERVEROUTPUT ON;

/*
Assumptions:
1. ACCOUNTS table has:
   - ACCOUNT_ID
   - ACCOUNT_TYPE
   - BALANCE

2. EMPLOYEES table has:
   - EMPLOYEE_ID
   - DEPARTMENT_ID
   - SALARY

Adjust table or column names if your schema uses different ones.
*/

/* Scenario 1:
   Process monthly interest for all savings accounts at 1%.
*/
CREATE OR REPLACE PROCEDURE ProcessMonthlyInterest
IS
BEGIN
    UPDATE accounts
    SET balance = balance + (balance * 0.01)
    WHERE account_type = 'SAVINGS';

    COMMIT;
    DBMS_OUTPUT.PUT_LINE('Monthly interest processed for all savings accounts.');
END;
/

/* Scenario 2:
   Update employee salary with a bonus percentage for a given department.
   Example: p_bonus_percentage = 10 means 10%.
*/
CREATE OR REPLACE PROCEDURE UpdateEmployeeBonus (
    p_department_id    IN employees.department_id%TYPE,
    p_bonus_percentage IN NUMBER
)
IS
BEGIN
    UPDATE employees
    SET salary = salary + (salary * p_bonus_percentage / 100)
    WHERE department_id = p_department_id;

    COMMIT;
    DBMS_OUTPUT.PUT_LINE('Employee bonus updated for department ' || p_department_id || '.');
END;
/

/* Scenario 3:
   Transfer funds between accounts after checking sufficient balance.
*/
CREATE OR REPLACE PROCEDURE TransferFunds (
    p_from_account_id IN accounts.account_id%TYPE,
    p_to_account_id   IN accounts.account_id%TYPE,
    p_amount          IN NUMBER
)
IS
    v_balance accounts.balance%TYPE;
BEGIN
    IF p_amount <= 0 THEN
        RAISE_APPLICATION_ERROR(-20001, 'Transfer amount must be greater than zero.');
    END IF;

    SELECT balance
    INTO v_balance
    FROM accounts
    WHERE account_id = p_from_account_id
    FOR UPDATE;

    IF v_balance < p_amount THEN
        RAISE_APPLICATION_ERROR(-20002, 'Insufficient balance in source account.');
    END IF;

    UPDATE accounts
    SET balance = balance - p_amount
    WHERE account_id = p_from_account_id;

    UPDATE accounts
    SET balance = balance + p_amount
    WHERE account_id = p_to_account_id;

    COMMIT;
    DBMS_OUTPUT.PUT_LINE(
        'Transfer of '
        || p_amount
        || ' completed from account '
        || p_from_account_id
        || ' to account '
        || p_to_account_id
        || '.'
    );
EXCEPTION
    WHEN NO_DATA_FOUND THEN
        ROLLBACK;
        RAISE_APPLICATION_ERROR(-20003, 'Source account not found.');
    WHEN OTHERS THEN
        ROLLBACK;
        RAISE;
END;
/
