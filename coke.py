def main():
    amount_due = 50
    print(f"Amount due: {amount_due} ")
    
    while amount_due > 0:
        coin = int(input("insert coin : "))
        
        if coin in [25,10,5]:
            amount_due -= coin
            if amount_due < 0:
                amount_due = 0
            print(f"Amount owed: {amount_due} ")
            
main()
        