def valid_numbers(s: str):
    n = len(s)
    start = 0
    end = n-1
    res = 0
    i=1
    while i<n:
        if s[i].isdigit():
            start=i
            i+=1
            while i<n and s[i].isdigit():
                i+=1
            end = i-1
            if s[start-1].isalpha() and end+1<n and s[end+1].isalpha():
                res+=1
        i+=1
    return res

print(valid_numbers("a12b34"))
