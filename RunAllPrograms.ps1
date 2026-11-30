$root = "C:\Users\DELL\Downloads\Basic Java"
Set-Location $root

function Run-Program([string]$name, [string]$inputText) {
    Write-Host "=== $name ==="
    if ([string]::IsNullOrEmpty($inputText)) {
        & java $name
    } else {
        $inputText | & java $name
    }
    Write-Host ""
}

$start = [int]$args[0]
$end = [int]$args[1]

for ($i = $start; $i -le $end; $i++) {
    switch ($i) {
        1  { Run-Program "Basic01_NameAgeDepartment" "" }
        2  { Run-Program "Basic02_TwoNumberSum" "10`n20" }
        3  { Run-Program "Basic03_AllBasicOperations" "20`n5" }
        4  { Run-Program "Basic04_RectangleArea" "12`n5" }
        5  { Run-Program "Basic05_CircleArea" "7" }
        6  { Run-Program "Basic06_CelsiusToFahrenheit" "25" }
        7  { Run-Program "Basic07_SwapWithThirdVariable" "10`n20" }
        8  { Run-Program "Basic08_SwapWithoutThirdVariable" "10`n20" }
        9  { Run-Program "Basic09_SimpleInterest" "1000`n5`n2" }
        10 { Run-Program "Basic10_AverageOfFive" "10`n20`n30`n40`n50" }
        11 { Run-Program "Conditional01_PositiveOrNegative" "-8" }
        12 { Run-Program "Conditional02_EvenOrOdd" "17" }
        13 { Run-Program "Conditional03_LargestOfTwo" "25`n18" }
        14 { Run-Program "Conditional04_LargestOfThree" "15`n42`n28" }
        15 { Run-Program "Conditional05_VotingEligibility" "18" }
        16 { Run-Program "Conditional06_LeapYear" "2024" }
        17 { Run-Program "Conditional07_VowelOrConsonant" "A" }
        18 { Run-Program "Conditional08_PassOrFail" "35" }
        19 { Run-Program "Conditional09_Grade" "82" }
        20 { Run-Program "Conditional10_DivisibleBy5And11" "55" }
        21 { Run-Program "Switch01_Calculator" "20`n+`n5" }
        22 { Run-Program "Switch02_DayOfWeek" "3" }
        23 { Run-Program "Switch03_MonthName" "12" }
        24 { Run-Program "Switch04_VowelUsingSwitch" "e" }
        25 { Run-Program "Switch05_ProductCategoryBill" "5`nA" }
        26 { Run-Program "Loop01_Print1To100" "" }
        27 { Run-Program "Loop02_PrintEven1To100" "" }
        28 { Run-Program "Loop03_PrintOdd1To100" "" }
        29 { Run-Program "Loop04_MultiplicationTable" "7" }
        30 { Run-Program "Loop05_SumOf1ToN" "10" }
        31 { Run-Program "Loop06_Factorial" "5" }
        32 { Run-Program "Loop07_Print100To1" "" }
        33 { Run-Program "Loop08_CountDigits" "12345" }
        34 { Run-Program "Loop09_SumOfDigits" "1234" }
        35 { Run-Program "Loop10_ReverseNumber" "12345" }
        36 { Run-Program "Number01_Palindrome" "121" }
        37 { Run-Program "Number02_Armstrong" "153" }
        38 { Run-Program "Number03_Prime" "29" }
        39 { Run-Program "Number04_Primes1To100" "" }
        40 { Run-Program "Number05_Factors" "12" }
        41 { Run-Program "Number06_GCD" "48`n18" }
        42 { Run-Program "Number07_LCM" "12`n18" }
        43 { Run-Program "Number08_Fibonacci" "10" }
        44 { Run-Program "Number09_PerfectNumber" "28" }
        45 { Run-Program "Number10_StrongNumber" "145" }
        46 { Run-Program "Pattern46_RightTriangleStars" "" }
        47 { Run-Program "Pattern47_InvertedRightTriangleStars" "" }
        48 { Run-Program "Pattern48_IncreasingNumberTriangle" "" }
        49 { Run-Program "Pattern49_RepeatedNumberTriangle" "" }
        50 { Run-Program "Pattern50_CenteredPyramid" "" }
        51 { Run-Program "Array01_InputAndDisplay10" "10`n20`n30`n40`n50`n60`n70`n80`n90`n100" }
        52 { Run-Program "Array02_SumOfElements" "10`n20`n30`n40`n50`n60`n70`n80`n90`n100" }
        53 { Run-Program "Array03_LargestElement" "10`n80`n25`n40`n5`n60`n35`n90`n15`n50" }
        54 { Run-Program "Array04_SmallestElement" "10`n80`n25`n40`n5`n60`n35`n90`n15`n50" }
        55 { Run-Program "Array05_CountEvenOdd" "10`n21`n32`n43`n54`n65`n76`n87`n98`n19" }
        56 { Run-Program "Array06_SearchElement" "10`n20`n30`n40`n50`n60`n70`n80`n90`n100`n70" }
        57 { Run-Program "Array07_ReverseArray" "10`n20`n30`n40`n50`n60`n70`n80`n90`n100" }
        58 { Run-Program "Array08_SortAscending" "50`n10`n40`n20`n90`n30`n80`n60`n100`n70" }
        59 { Run-Program "Array09_SecondLargest" "10`n80`n25`n40`n5`n60`n35`n90`n15`n50" }
        60 { Run-Program "Array10_RemoveDuplicates" "10`n20`n10`n30`n20`n40`n50`n30`n60`n40" }
    }
}
