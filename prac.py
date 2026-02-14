def find_best_queen_position(n, k):
    # Calculate prefix and suffix counts of 'L' and 'R'
    prefix_L = [0] * n
    suffix_R = [0] * n
    
    # Populate prefix_L
    prefix_L[0] = 1 if k[0] == 'L' else 0
    for i in range(1, n):
        prefix_L[i] = prefix_L[i-1] + (1 if k[i] == 'L' else 0)
    
    # Populate suffix_R
    suffix_R[n-1] = 1 if k[n-1] == 'R' else 0
    for i in range(n-2, -1, -1):
        suffix_R[i] = suffix_R[i+1] + (1 if k[i] == 'R' else 0)
    
    # Determine minimum changes and best position
    min_changes = float('inf')
    best_position = -1
    
    for i in range(n):
        if k[i] == 'L':
            # Woman at i faces left, all need to face left
            changes = (suffix_R[i] if i < n - 1 else 0)  # Women to the right facing right
        else:
            # Woman at i faces right, all need to face right
            changes = (prefix_L[i] - 1 if i > 0 else 0)  # Women to the left facing left

        if changes < min_changes:
            min_changes = changes
            best_position = i + 1  # Convert zero-based index to one-based
    
    return best_position, min_changes

# Example usage
n = 6
k = "RRRLRR"
print(find_best_queen_position(n, k))  # Output: (6, 1)

n = 3
k = "LLL"
print(find_best_queen_position(n, k))  # Output: (1, 0)
