# WhatsApp Chatbot Backend 

This is a simple simulation of a WhatsApp chatbot backend built using Java and Spring Boot. It exposes a REST API that receives messages and returns predefined responses.


* REST endpoint: `/webhook` (POST)
* Accepts JSON input simulating WhatsApp messages
* Basic response handling:

    * `Hi` → `Hello`
    * `Bye` → `Goodbye`
    * other inputs → `Only understand hi and bye`
* Logs all incoming messages and outgoing replies



## API Endpoint

``
POST /webhook
``

## Request Body

``
{
  "message": "Hi"
}
``

## Response

``
Hello
``

hello hello
