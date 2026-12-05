# 748317
from math import sqrt

def is_prime(n):
    if n <= 1:
        return False
    for i in range(2, int(sqrt(n)) + 1):
        if n % i == 0:
            return False
    return True

def is_truncatable_prime(n):
    if n < 10: # single digits do not count
        return False 


    n_str = str(n)
    for i in range(len(n_str)):
        if not is_prime(int(n_str[i:])):
            return False

    for i in range(len(n_str)):
        if not is_prime(int(n_str[:len(n_str) - i])):
            return False

    return True


    
count = 0
total_sum = 0
for num in range(11, 1000000): 
    if is_truncatable_prime(num):
        count += 1
        total_sum += num

print(total_sum)
