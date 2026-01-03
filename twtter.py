def main():
    text = input("Input: ")

    output = ""

    for char in text:
        if char.lower() not in ['a', 'e', 'i', 'o', 'u']:
            output += char
    print(f"Output: {output}")

main()