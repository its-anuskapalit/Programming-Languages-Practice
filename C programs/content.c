function longest_substring(string)
    max_length = 0
    n = length(string)
    for i = 1 to n do
        for j = i+1 to n+1 do
            substring = string[i:j-1]
            ascii_sum = 0
            for k = 1 to length(substring) do
                ascii_sum = ascii_sum + ord(substring[k])
            end for
            expected_sum = (j-i)*(ord('a') + length(substring) - 1) / 2
            if ascii_sum = expected_sum then
                length = j - i
                if length > max_length then
                    max_length = length
                end if
            end if
        end for
    end for
    return max_length
end function
