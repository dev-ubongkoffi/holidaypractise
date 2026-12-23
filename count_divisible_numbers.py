divide_by_5 = 0
divide_by_7 = 0

for count in range(1, 101):

    if count % 5 == 0:
        divide_by_5 += 1

    if count % 7 == 0:
        divide_by_7 += 1

print("Numbers divisible by 5:", divide_by_5)
print("Numbers divisible by 7:", divide_by_7)
