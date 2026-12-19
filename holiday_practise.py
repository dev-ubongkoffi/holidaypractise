originalNumber = 5837

number = originalNumber

reversedNumber = 0

count = 0

while number > 0:

    digit = number % 10

    reversedNumber = reversedNumber * 10 + digit

    number = number // 10

    count += 1


print(reversedNumber)

if reversedNumber == originalNumber:

    print("The number is a palindrome")

else:

    print("The number is not a palindrome")


# system design
# debugging
# engineering judgement
