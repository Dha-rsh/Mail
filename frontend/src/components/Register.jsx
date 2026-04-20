import { useState } from "react";

export default function Register() {
  const [name, setName] = useState("");
  const [email, setEmail] = useState("");
  const [password, setPassword] = useState("");
const [emailStatus, setEmailStatus] = useState("");
  const handleRegister = async () => {
    const res = await fetch("http://localhost:8080/MailBackend/register", {
      method: "POST",
      headers: {
        "Content-Type": "application/json"
      },
      body: JSON.stringify({email, password,name })
    });

    if (res.ok) {
      alert("Registered successfully");
      window.location.href = "/";
    } else {
      alert("Registration failed");
    }
  };
  const checkEmail=async(value)=>{
    setEmail(value)
    const res=await fetch("http://localhost:8080/MailBackend/checkmail?email="+value,
    );
     const data = await res.json();

    if (data.exists) { 
      setEmailStatus("Email already exists ❌");
    } else {
      setEmailStatus("Email available ✅");
    }

  };

  return (
    <div style={styles.container}>
      <h2>Register</h2>
      <input
        placeholder="Name"
        onChange={(e) => setName(e.target.value)}
        style={styles.input}
      />
      <input
        placeholder="Email"
        onChange={(e) => checkEmail(e.target.value)}
        style={styles.input}
      />
      <p>{emailStatus}</p>
     
      <input
        type="password"
        placeholder="Password"
        onChange={(e) => setPassword(e.target.value)}
        style={styles.input}
      />
      <button onClick={handleRegister} style={styles.button}>
        Register
      </button>

      <p>
        Already have an account? <a href="/">Login</a>
      </p>
    </div>
  );
}

const styles = {
  container: { width: "300px", margin: "100px auto", textAlign: "center" },
  input: { display: "block", margin: "10px 0", padding: "8px", width: "100%" },
  button: { padding: "10px", width: "100%" }
};