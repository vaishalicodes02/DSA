# Build Array from Permutation

| Field | Value |
|-------|-------|
| **Platform** | LeetCode |
| **Difficulty** | Easy |
| **Language** | java |
| **Solved On** | December 29, 2026 |
| **Link** | [View Problem](https://leetcode.com/problems/build-array-from-permutation/) |
| **Runtime** | 1 ms |
| **Memory** | 46.7 MB |

## Problem Description

<p>Given a <strong>zero-based permutation</strong> <code>nums</code> (<strong>0-indexed</strong>), build an array <code>ans</code> of the <strong>same length</strong> where <code>ans[i] = nums[nums[i]]</code> for each <code>0 &lt;= i &lt; nums.length</code> and return it.</p>

<p>A <strong>zero-based permutation</strong> <code>nums</code> is an array of <strong>distinct</strong> integers from <code>0</code> to <code>nums.length - 1</code> (<strong>inclusive</strong>).</p>

<p>&nbsp;</p>
<p><span class="float-right -my-0.5 ml-2 inline-flex select-none items-center" data-example-lang-controls=""><span role="group" class="inline-flex h-6 items-center rounded-sd-md bg-sd-muted p-0.5" data-example-lang-toggle=""><button type="button" aria-pressed="true" class="h-5 max-w-[10rem] truncate whitespace-nowrap rounded-sd-sm border px-2 text-xs font-normal leading-none border-sd-border bg-sd-background text-sd-foreground">Original</button><button type="button" aria-pressed="false" class="h-5 max-w-[10rem] truncate whitespace-nowrap rounded-sd-sm border px-2 text-xs font-normal leading-none border-transparent text-sd-muted-foreground hover:text-sd-foreground">Java</button></span></span><strong class="example">Example 1:</strong></p>

<pre><strong>Input:</strong> nums = [0,2,1,5,3,4]
<strong>Output:</strong> [0,1,2,4,5,3]<strong>
Explanation:</strong> The array ans is built as follows: 
ans = [nums[nums[0]], nums[nums[1]], nums[nums[2]], nums[nums[3]], nums[nums[4]], nums[nums[5]]]
    = [nums[0], nums[2], nums[1], nums[5], nums[3], nums[4]]
    = [0,1,2,4,5,3]</pre>

<p><strong class="example">Example 2:</strong></p>

<pre><strong>Input:</strong> nums = [5,0,1,2,3,4]
<strong>Output:</strong> [4,5,0,1,2,3]
<strong>Explanation:</strong> The array ans is built as follows:
ans = [nums[nums[0]], nums[nums[1]], nums[nums[2]], nums[nums[3]], nums[nums[4]], nums[nums[5]]]
    = [nums[5], nums[0], nums[1], nums[2], nums[3], nums[4]]
    = [4,5,0,1,2,3]</pre>

<p>&nbsp;</p>
<p><strong>Constraints:</strong></p>

<ul>
	<li><code>1 &lt;= nums.length &lt;= 1000</code></li>
	<li><code>0 &lt;= nums[i] &lt; nums.length</code></li>
	<li>The elements in <code>nums</code> are <strong>distinct</strong>.</li>
</ul>

<p>&nbsp;</p>
<p><strong>Follow-up:</strong> Can you solve it without using an extra space (i.e., <code>O(1)</code> memory)?</p>


##  Top Community Optimal Approach

<details>
<summary>Click to expand</summary>

**Title**: Java | O(1) Space / O(n) Time
**Author**: [@EOAndersson](https://leetcode.com/EOAndersson/)
**Upvotes**: 131 👍
**Link**: [View Original Post](https://leetcode.com/problems/build-array-from-permutation/solutions/1315480/)

---

Firstly, the naive O(n) space solution practically appears in full in the problem statement, so having it be a part of a weekly contest is questionable. A simple solution would look something like this:
```
public int[] buildArray(int[] nums) {
	int[] ans = new int[nums.length];
	for(int i = 0; i < nums.length; i++)
		ans[i] = nums[nums[i]];
	return ans;
}
```

In order to optimize the solution somewhat, and to meet the Follow-Up requirement for O(1) space complexity, we can rely on bit-shifting, something which is possible due to the low values in `nums`. My solution is as follows:

```
public int[] buildArray(int[] nums) {
	int mask = 1023; // Decimal value of the binary number \'1111111111\'
	for(int i = 0; i < nums.length; i++)
		nums[i] |= (nums[nums[i]] & mask) << 10;
	for(int i = 0; i < nums.length; i++)
		nums[i] = nums[i] >> 10;
	return nums;
}
```

**EDIT:** Here\'s an image I made to somewhat illustrate the process:
![image](https://assets.leetcode.com/users/images/a44e1990-651b-48ab-b130-4bd74f2bd403_1626099830.2351632.png)


</details>
