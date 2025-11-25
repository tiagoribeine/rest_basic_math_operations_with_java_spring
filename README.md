<h1 xmlns="http://www.w3.org/1999/html" xmlns="http://www.w3.org/1999/html"> Math Operations REST API </h1>

A complete RESTful API built with Spring Boot for mathematical operations, featuring custom exception handling and international number format support.

<h3> Features: </h3>

<ul>
<li> Mathematical Operations: Addition, subtraction, multiplication, exponentiation, and square root </li>
<li>  Support: Accepts numbers with commas (Brazilian format) and decimal points </li>
<li> Custom Error Handling: Clear messages and appropriate HTTP status codes </li>
<li> RESTful Architecture: Clean, semantic design following REST principles </li>
<li> JSON Responses: Structured and consistent responses </li>
</ul>

<h3> Technologies Used: </h3>

<ol>
<li>Java 21 - Programming language </li>
<li>Spring Boot 3.4.12 - Main framework </li>
<li>Spring Web MVC - For REST API construction </li>
<li>Maven - Dependency management </li>
<li>Jackson - Automatic JSON serialization </li>

src/ <br>
├── main/ <br>
│   ├── java/ <br>
│   │   └── tiagoribeine/ <br>
│   │       └── com/<br>
│   │           └── github/ <br>
│   │               ├── controller/ <br>
│   │               │   └── MathController.java <br>
│   │               ├── exception/ <br>
│   │               │   ├── UnsupportedMathOperationException.java <br>
│   │               │   └── handler/ <br>
│   │               │       └── CustomEntityResponseHandler.java <br>
│   │               ├── model/ <br>
│   │               │   └── MathModel.java <br>
│   │               └── NumberConverter.java <br>
│   └── resources/<br>
│       └── application.properties

<h3> Prerequisites </h3>
<ul>
<li>Java 21 or higher</li>
<li> Maven 3.6+</li>
<li>Git</li>
</ul>

<h3> Supported Number Formats </h3>
<ul>
<li> The API accepts the following formats: </li>
<li> Comma as decimal separator: 3,5 </li>
<li> Point as decimal separator: 3.5 </li>
<li> Whole Numbers: 10, -5, 0 </li>
</ul>

<h2> Step by Step</h2>

<ol>
<li> Clone the repository</li>
<pre><code>git clone https://github.com/your-username/math-operations-api.git
cd math-operations-api </code></pre>

<li>Run the application</li>
<pre><code>mvn spring-boot:run</code></pre>

<li>Access the API</li>
<pre><code>http://localhost:8080</code></pre>
</ol>
<h2> API Endpoints </h2>

<h3> Addition </h3>

<pre><code>GET /math/sum/{numberOne}/{numberTwo}</code></pre>

<h4> Example: </h4>
<pre><code>curl http://localhost:8080/math/sum/3,5/2,5</code></pre>

<h4>Response </h4>
<pre><code>{
  "operation": "Sum",
  "numberOne": 3.5,
  "numberTwo": 2.5,
  "result": 6.0
}</code></pre>

<h3> Subtraction </h3>

<pre><code>GET /math/subtraction/{numberOne}/{numberTwo}</code></pre>


