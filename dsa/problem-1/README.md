Here, to solve this question two pointer approach is used
Given 2 lists l1, l2

'i' points to the first element in l1
'j' points to the first element in l2

let us consider that 
i points to [a, b]
j points to [c, d]

here we will find max(a, c) and min(b, d) because that is the common session between them
example: let, [a, b] = [5, 10];
         let, [c, d] = [2, 9];

         here the common region is 5 and 9 which are max(5, 2) and min(9, 10) respectively

         and we need to check if(min(b, d) - max(a, c) >= m), if yes will return it 

         or else we will move the i pointer if(d > b) because there are some time in 'j' so we can check with the next i pointing element
          or we will movw the pointer j

          these whole movement occurs only when both i and j are in their arrays limit i.e, i<l1.length and j<l2.length


          Here the time complexity will be O(l1.length + l2.length)
          and the space complexity will be O(1) as we are not using any extra space to solve the problem