# Use-case: Update user profile
1. Retrieve the existing profile data from the db
2. Compare the new profile data to the existing customer
3. If there are no changes: do nothing
4. if either the name or email has changed: update the db
5. if the email has changed: send a verification email to then new address.