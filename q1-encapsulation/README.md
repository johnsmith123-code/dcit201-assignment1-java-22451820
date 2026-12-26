# Mobile Money Wallet

## Why is there no setBalance()?

There is no setBalance() method because users should not change their wallet balance directly. All changes must happen through controlled methods such as deposit(), withdraw() and transfer().

## Why is there no getPin()?

There is no getPin() method because the PIN is private and confidential. Allowing other classes to access it could expose the user's security information.

## What could go wrong if balance were public?

If balance were public, anyone could change it directly without following the wallet rules. Someone could increase their balance without depositing money or reduce another person's balance.

Keeping balance private protects the wallet and prevents unauthorized changes.

## Conclusion

Encapsulation protects sensitive information and ensures that data is accessed or modified only through controlled methods.