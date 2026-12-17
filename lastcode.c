
#include<stdlib.h>

int main(void) {
  int m[3][3], i, j;
  for (i = 0; i < 3; i++) {
    for (j = 0; j < 3; j++) {
      scanf("%d", & m[i][j]);
    }

  }
  printf("\n\t");

  for (i = 0; i < 3; i++) {
    printf("\n");
    for (j = 0; j < 3; j++) {

      printf("%6d ", m[i][j]);

    }

  }
  printf("\n");
  int suma1, suma2;
  int sumaf[3], sumac[3];
  for (i = 0; i < 3; i++) {
    suma1 = 0;
    for (j = 0; j < 3; j++) {
      suma1 = suma1 + m[i][j];
    }
    sumaf[i] = suma1;
  }

  for (i = 0; i < 3; i++) {
    printf("%d\n", sumaf[i]);
  }
  for (j = 0; j < 3; j++) {
    suma2 = 0;
    for (i = 0; i < 3; i++) {
      suma2 = suma2 + m[i][j];
    }
    sumac[j] = suma2;
  }

  for (j = 0; j < 3; j++) {
    printf("%d\n", sumac[j]);

  }
  printf("\n\t");
  for (i = 0; i < 3; i++) {
    printf("\n");
    for (j = 0; j < 3; j++) {
      printf("%d ", m[i][j]);
      printf("%d ", sumaf[i]);
    }

  }
  printf("\n");
  for (j = 0; j < 3; j++) {

    printf("%d", sumac[j]);
  }

  system("pause");
  return (0);
}