// Laptop Repair System in C programming language
#include <stdio.h>
#include <stdlib.h>
#include <string.h>
#define MAX_CLIENTS 100
#define MAX_LAPTOPS 500
#define MAX_EXPERTS 10
// Struct for client records
struct ClientRecord {
    int clientID;
    char name[50];
    char phone[20];
};

// Struct for laptop details
struct LaptopDetails {
    int laptopID;
    char brand[50];
    char model[50];
    char problem[100];
    int expertID;
};

// Struct for expert details
struct ExpertDetails {
    int expertID;
    char name[50];
    char phone[20];
};

// Function to add a new client record
void addClientRecord(struct ClientRecord *clientRecords, int *numClients) {
     FILE *fp;
     fp = fopen("clientrecord.txt","a+");
     if (fp == NULL)
        return -1;
     else
    printf("Enter client name: ");
    scanf("%s", clientRecords[*numClients].name);
    fprintf(fp, "Your name %s\n", clientRecords[*numClients].name);
    printf("Enter client phone: ");
    scanf("%s", clientRecords[*numClients].phone);
    fprintf(fp, "Your name %s\n", clientRecords[*numClients].phone);
    clientRecords[*numClients].clientID = (*numClients) + 1;
    (*numClients)++;
    printf("Client record added.\n");
}

// Function to add a new laptop detail
void addLaptopDetails(struct LaptopDetails *laptopDetails, int *numLaptops) {
    printf("Enter laptop brand: ");
    scanf("%s", laptopDetails[*numLaptops].brand);
    printf("Enter laptop model: ");
    scanf("%s", laptopDetails[*numLaptops].model);
    printf("Enter problem: ");
    scanf("%s", laptopDetails[*numLaptops].problem);
    laptopDetails[*numLaptops].laptopID = (*numLaptops) + 1;
    laptopDetails[*numLaptops].expertID = -1; // Set expert ID to -1 (unassigned)
    (*numLaptops)++;
    printf("Laptop detail added.\n");
}

// Function to update a client record
void updateClientRecord(struct ClientRecord *clientRecords, int numClients) {
    int clientID;
    printf("Enter client ID to update: ");
    scanf("%d", &clientID);
    for (int i = 0; i < numClients; i++) {
        if (clientRecords[i].clientID == clientID) {
            printf("Enter new client name: ");
            scanf("%s", clientRecords[i].name);
            printf("Enter new client phone: ");
            scanf("%s", clientRecords[i].phone);
            printf("Client record updated.\n");
            return;
        }
    }
    printf("Client not found.\n");
}

// Function to delete a client record
void deleteClientRecord(struct ClientRecord *clientRecords, int *numClients) {
    int clientID;
    printf("Enter client ID to delete: ");
    scanf("%d", &clientID);
    for (int i = 0; i < (*numClients); i++) {
        if (clientRecords[i].clientID == clientID) {
            // Shift remaining records left by one position
            for (int j = i; j < (*numClients) - 1; j++) {
                clientRecords[j] = clientRecords[j + 1];
            }
            (*numClients)--;
            printf("Client record deleted.\n");
            return;
        }
    }
    printf("Client not found.\n");
}


// Function to update a laptop detail
void updateLaptopDetails(struct LaptopDetails *laptopDetails, int numLaptops) {
    int laptopID;
    printf("Enter laptop ID to update: ");
    scanf("%d", &laptopID);
    for (int i = 0; i < numLaptops; i++) {
        if (laptopDetails[i].laptopID == laptopID) {
            printf("Enter new brand: ");
            scanf("%s", laptopDetails[i].brand);
            printf("Enter new model: ");
            scanf("%s", laptopDetails[i].model);
            printf("Enter new problem: ");
            scanf("%s", laptopDetails[i].problem);
            printf("Laptop detail updated.\n");
            return;
        }
    }
    printf("Laptop not found.\n");
}

// Function to delete a laptop detail
void deleteLaptopDetails(struct LaptopDetails *laptopDetails, int *numLaptops) {
    int laptopID;
    printf("Enter laptop ID to delete: ");
    scanf("%d", &laptopID);
    for (int i = 0; i < (*numLaptops); i++) {
        if (laptopDetails[i].laptopID == laptopID) {
            // Shift remaining records left by one position
            for (int j = i; j < (*numLaptops) - 1; j++) {
                laptopDetails[j] = laptopDetails[j + 1];
            }
            (*numLaptops)--;
            printf("Laptop detail deleted.\n");
            return;
        }
    }
    printf("Laptop not found.\n");
}

// Function to add a new expert detail
void addExpertDetail(struct ExpertDetails *expertDetails, int *numExperts) {
    printf("Enter expert name: ");
    scanf("%s", expertDetails[*numExperts].name);
    printf("Enter expert phone: ");
    scanf("%s", expertDetails[*numExperts].phone);
    expertDetails[*numExperts].expertID = (*numExperts) + 1;
    (*numExperts)++;
    printf("Expert detail added.\n");
}

// Function to assign an expert to a laptop
void assignExpert(struct LaptopDetails *laptopDetails, int numLaptops, struct ExpertDetails *expertDetails, int numExperts) {
    int laptopID, expertID;
    printf("Enter laptop ID to assign expert: ");
    scanf("%d", &laptopID);
    for (int i = 0; i < numLaptops; i++) {
        if (laptopDetails[i].laptopID == laptopID) {
            printf("Enter expert ID: ");
            scanf("%d", &expertID);
            for (int j = 0; j < numExperts; j++) {
                if (expertDetails[j].expertID == expertID) {
                    laptopDetails[i].expertID = expertID;
                    printf("Expert assigned to laptop.\n");
                    return;
                }
            }
            printf("Expert not found.\n");
            return;
        }
    }
    printf("Laptop not found.\n");
}

// Function to print all client records
void printAllClients(struct ClientRecord *clientRecords, int numClients) {
    printf("ID\tName\tPhone\n");
    for (int i = 0; i < numClients; i++) {
        printf("%d\t%s\t%s\n", clientRecords[i].clientID, clientRecords[i].name, clientRecords[i].phone);
    }
}

// Function to print all laptop details
void printAllLaptops(struct LaptopDetails *laptopDetails, int numLaptops, struct ExpertDetails *expertDetails, int numExperts) {
    printf("ID\tBrand\tModel\tProblem\tExpert\n");
    for (int i = 0; i < numLaptops; i++) {
        printf("%d\t%s\t%s\t%s\t", laptopDetails[i].laptopID, laptopDetails[i].brand, laptopDetails[i].model, laptopDetails[i].problem);
        if (laptopDetails[i].expertID == -1) {
            printf("Unassigned\n");
        } else {
            for (int j = 0; j < numExperts; j++) {
                if (expertDetails[j].expertID == laptopDetails[i].expertID) {
                    printf("%s\n", expertDetails[j].name);
                    break;
                }
            }
        }
    }
}


int main() {
    struct ClientRecord clientRecords[MAX_CLIENTS];
    struct LaptopDetails laptopDetails[MAX_LAPTOPS];
    struct ExpertDetails expertDetails[MAX_EXPERTS];
    int numClients = 0;
    int numLaptops = 0;
    int numExperts = 0;
    int choice;

    do {
        printf("Enter your choice:\n");
        printf("1. Add record of client\n");
        printf("2. Add details of laptop\n");
        printf("3. Update/Delete record of client\n");
        printf("4. Update record of laptop\n");
        printf("5. Delete record of laptop\n");
        printf("6. Add expert detail\n");
        printf("7. Assign expert to laptop\n");
        printf("8. View all client records\n");
        printf("9. View all laptop details\n");
        printf("10. Exit\n");
        scanf("%d", &choice);

        switch (choice) {
            case 1:
                addClientRecord(clientRecords, &numClients);
                break;
            case 2:
                addLaptopDetails(laptopDetails, &numLaptops);
                break;
            case 3:
                updateClientRecord(clientRecords, &numClients);
                break;
            case 4:
                updateLaptopDetails(laptopDetails, numLaptops);
                break;
            case 5:
                deleteLaptopDetails(laptopDetails, &numLaptops);
                break;
            case 6:
                addExpertDetail(expertDetails, &numExperts);
                break;
            case 7:
                assignExpert(laptopDetails, numLaptops, expertDetails, numExperts);
                break;
            case 8:
                printAllClients(clientRecords, numClients);
                break;
            case 9:
                printAllLaptops(laptopDetails, numLaptops, expertDetails, numExperts);
                break;
            case 10:
                printf("Exiting program.\n");
                break;
            default:
                printf("Invalid choice.\n");
                break;
        }
    } while (choice != 10);

    return 0;
}
