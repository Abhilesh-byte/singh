def main():
    name = input("what is your name?").strip().title()
    #  split user name into first and last name
    hello(name)

def hello(to = "world"):
    print("hello,", to)
    
    
main()
