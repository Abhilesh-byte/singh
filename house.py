name = input("What's your name? ")
'''
if name == "Abhi":
    print("Nonar ")
elif name == "Nilesh":
    print("Nonar")
elif name == "kamlesh":
    print("Nonar")
elif name == "Ranjeet singh":
    print("Ramgadh")
else:
    print("Who are you?") '''

match name :
    case "Abhi" | "Nilesh" | "kamlesh":
        print("Nonar")
    case "Ranjeet singh":
        print("Ramgadh")
    case _:
        print("Who are you?")