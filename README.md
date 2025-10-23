# customerReward
CustomerRewards program

rewards
│── docs/                          # Documentation & screenshots
│── src/main/java/com/charter/rewards

│   ├── controller/                 # REST Controllers
│   ├── dto/                        # DTO classes
│   ├── entity/                     # JPA Entities
│   ├── exception/                  # Exception handling
│   ├── repository/                 # Spring Data JPA repositories
│   ├── security/                   # JWT + Spring Security setup
│   ├── service/                    # Service interfaces
│   ├── serviceImpl/                # Service implementations
│   ├── util/                       # Utilities (JWT Utils, etc.)
│   └── RewardsApplication.java     # Main entry point
│
│── src/main/resources
│   ├── application.properties      # App configuration
│   └── Table.sql                   # Initial SQL setup
│
│── test/java/com/charter/rewards   # Unit & Integration Tests
│── pom.xml                         # Maven dependencies
│── README.md                       # Documentation (this file)

#Tech Stack
Java 21
Spring Boot
Spring Security + JWT
Lombok
JPA/Hibernate
Postman
H2 / MySQL Database (configurable)
Maven

#API Endpoint(Postman)
http://localhost:8080/api


Get Transactions by Customer Endpoint: GET /api/{customerId}/transactions

[
    {
        "date": "2025-06-15",
        "amount": 120.0,
        "product": "Laptop",
        "rewardPoints": 90
    },
    {
        "date": "2025-07-05",
        "amount": 75.0,
        "product": "Headphones",
        "rewardPoints": 25
    },
    {
        "date": "2025-08-10",
        "amount": 200.0,
        "product": "Smartphone",
        "rewardPoints": 250
    }
]


#All Customers Rewards Endpoint: GET /api/rewards/summary

[
    {
        "customerId": 1,
        "custName": "John Doe",
        "phoneNo": "$2a$10$g8S4kPvrcZZPFt2IMLJGAOhPfQHcQcGPsUxn4uhfmBNXxU7..UeyO",
        "monthlyRewards": {
            "2025-07": 25,
            "2025-06": 90,
            "2025-08": 250
        },
        "totalRewards": 365,
        "transactions": [
            {
                "date": "2025-06-15",
                "amount": 120.0,
                "product": "Laptop",
                "rewardPoints": 90
            },
            {
                "date": "2025-07-05",
                "amount": 75.0,
                "product": "Headphones",
                "rewardPoints": 25
            },
            {
                "date": "2025-08-10",
                "amount": 200.0,
                "product": "Smartphone",
                "rewardPoints": 250
            }
        ]
    },
    {
        "customerId": 2,
        "custName": "Jack",
        "phoneNo": "$2a$10$o0s7b3RhtxDZAZWp4ZPdze5FqJkI9NXaceH.7LhjC4p9i7rTDDH2m",
        "monthlyRewards": {
            "2025-05": 250,
            "2025-07": 150,
            "2025-06": 25
        },
        "totalRewards": 425,
        "transactions": [
            {
                "date": "2025-07-15",
                "amount": 150.0,
                "product": "Laptop",
                "rewardPoints": 150
            },
            {
                "date": "2025-06-05",
                "amount": 75.0,
                "product": "Headphones",
                "rewardPoints": 25
            },
            {
                "date": "2025-05-10",
                "amount": 200.0,
                "product": "Smartphone",
                "rewardPoints": 250
            }
        ]
    },
    {
        "customerId": 3,
        "custName": "John Doe",
        "phoneNo": "9876543210",
        "monthlyRewards": {
            "2025-07": 25,
            "2025-06": 90,
            "2025-08": 250
        },
        "totalRewards": 365,
        "transactions": [
            {
                "date": "2025-06-15",
                "amount": 120.0,
                "product": "Laptop",
                "rewardPoints": 90
            },
            {
                "date": "2025-07-05",
                "amount": 75.0,
                "product": "Headphones",
                "rewardPoints": 25
            },
            {
                "date": "2025-08-10",
                "amount": 200.0,
                "product": "Smartphone",
                "rewardPoints": 250
            }
        ]
    }
    
#Rewards by Date Range
Endpoint: GET /api/{customerId}/rewards?startDate=2025-08-01&endDate=2025-08-31

{
    "customerId": 1,
    "custName": "John Doe",
    "phoneNo": "$2a$10$g8S4kPvrcZZPFt2IMLJGAOhPfQHcQcGPsUxn4uhfmBNXxU7..UeyO",
    "monthlyRewards": {
        "2025-07": 25,
        "2025-06": 90,
        "2025-08": 250
    },
    "totalRewards": 365,
    "transactions": [
        {
            "date": "2025-06-15",
            "amount": 120.0,
            "product": "Laptop",
            "rewardPoints": 90
        },
        {
            "date": "2025-07-05",
            "amount": 75.0,
            "product": "Headphones",
            "rewardPoints": 25
        },
        {
            "date": "2025-08-10",
            "amount": 200.0,
            "product": "Smartphone",
            "rewardPoints": 250
        }
    ],
    "timeFrame": {
        "endDate": "2025-08-30",
        "startDate": "2025-06-01"
    }
}
