This is an implementation based question

let the totalsum of the array elements is 10

first we consider the array as 1, 2, 3, 4 and the sum of this array according to the question be 20
    if we rotate it it will become 2, 3, 4, 1 and the sum of this array is 14

    from first position to second position
        the array sum is subtracted with all the elements except the first element and (n-1)*firstelement is added

        because all elements are moving one step back which means they reducing by one multiple
        and the first element is moved to the last position so we are adding n-1 times of the first element

        20 - (10-1) + 3*1 = 14

        we will do this for every element and return the maximum sum

        The time complexity of the solution would be O(n) where n is the size of the array
        and the space complexity will be O(1) as we are not using any extra space to solve the problem