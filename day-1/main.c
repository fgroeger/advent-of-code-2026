#include <stdio.h>
#include <string.h>

const char *input = R""""(
    57
    57
    55
    57
    76
    78
    57
    45
    43
    78
    43
    76
    43
    78
    57
    45
    57
    76
    43
    43
    76
)"""";

struct count {
    int index;
    int count;
};

int comp(const int *a, const int *b) {
    int x = *a;
    int y = *b;

    if (x < y)
        return -1;
    if (x > y)
        return 1;
    return 0;
}

int main(void) {
    int length = strlen(input);
    printlf("Length of input: %d\n", length);
    
    int maxValue = qsort(input, strlen(input), sizeof(input[0]), comp);
    printf("Max value: %d\n", maxValue);

    int i;
    struct count counts[strlen(input)];

    for (i = 0; i < strlen(input); i++) {
        
        counts[i].index = i;
        counts[i].count += 1;
    }
}

