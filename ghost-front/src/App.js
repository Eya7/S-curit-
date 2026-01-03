import { useEffect, useState } from "react";

function App() {
  const [username, setUsername] = useState("");
  const [password, setPassword] = useState("");
  const [content, setContent] = useState("");
  const [messages, setMessages] = useState([]);
  const [loggedIn, setLoggedIn] = useState(false);
  const [status, setStatus] = useState("");

  const api = "http://localhost:8081/backend/api";

  const login = async () => {
    const res = await fetch(`${api}/login`, {
      method: "POST",
      headers: { "Content-Type": "application/x-www-form-urlencoded" },
      body: `username=${username}&password=${password}`,
      credentials: "include"
    });

    if (res.ok) {
      setLoggedIn(true);
      setStatus("LOGIN SUCCESS");
      loadMessages();
    } else {
      setStatus("LOGIN FAILED");
    }
  };

  const logout = async () => {
    await fetch(`${api}/logout`, {
      method: "POST",
      credentials: "include"
    });
    setLoggedIn(false);
    setMessages([]);
    setStatus("LOGGED OUT");
  };

  const sendMessage = async () => {
    const res = await fetch(`${api}/messages/send`, {
      method: "POST",
      headers: { "Content-Type": "application/x-www-form-urlencoded" },
      body: `content=${content}`,
      credentials: "include"
    });

    if (res.ok) {
      setContent("");
      setStatus("MESSAGE SENT");
      loadMessages();
    } else {
      setStatus("NOT AUTHORIZED");
    }
  };

  const loadMessages = async () => {
    const res = await fetch(`${api}/messages`, {
      credentials: "include"
    });

    if (res.ok) {
      const data = await res.json();
      setMessages(data);
    }
  };

  const styles = {
    page: {
      minHeight: "100vh",
      background: "linear-gradient(135deg, #1f1c2c, #928dab)",
      display: "flex",
      alignItems: "center",
      justifyContent: "center",
      fontFamily: "Arial"
    },
    card: {
      background: "white",
      padding: 25,
      borderRadius: 12,
      width: 400,
      boxShadow: "0 10px 30px rgba(0,0,0,0.25)"
    },
    title: {
      textAlign: "center",
      color: "#5b2cff"
    },
    input: {
      width: "100%",
      padding: 10,
      marginBottom: 10,
      borderRadius: 6,
      border: "1px solid #ccc"
    },
    button: {
      width: "100%",
      padding: 10,
      background: "#5b2cff",
      color: "white",
      border: "none",
      borderRadius: 6,
      cursor: "pointer",
      marginBottom: 10
    },
    logout: {
      background: "#ff4d4d"
    },
    message: {
      background: "#f4f4f4",
      padding: 8,
      borderRadius: 6,
      marginBottom: 5,
      fontSize: 14
    },
    status: {
      textAlign: "center",
      fontWeight: "bold",
      marginTop: 10,
      color: status.includes("SUCCESS") || status.includes("SENT")
        ? "green"
        : status.includes("FAILED") || status.includes("NOT")
        ? "red"
        : "#333"
    }
  };

  return (
    <div style={styles.page}>
      <div style={styles.card}>
        <h2 style={styles.title}>👻 Ghost App</h2>

        {!loggedIn ? (
          <>
            <input
              style={styles.input}
              placeholder="Username"
              onChange={e => setUsername(e.target.value)}
            />
            <input
              style={styles.input}
              type="password"
              placeholder="Password"
              onChange={e => setPassword(e.target.value)}
            />
            <button style={styles.button} onClick={login}>
              Login
            </button>
          </>
        ) : (
          <>
            <input
              style={styles.input}
              placeholder="Message"
              value={content}
              onChange={e => setContent(e.target.value)}
            />
            <button style={styles.button} onClick={sendMessage}>
              Send Message
            </button>

            <div>
              <h4>Messages</h4>
              {messages.map(m => (
                <div key={m.id} style={styles.message}>
                  {m.content}
                </div>
              ))}
            </div>

            <button
              style={{ ...styles.button, ...styles.logout }}
              onClick={logout}
            >
              Logout
            </button>
          </>
        )}

        {status && <p style={styles.status}>{status}</p>}
      </div>
    </div>
  );
}

export default App;
