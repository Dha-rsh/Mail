import { useEffect, useState } from "react";
import "./Dashboard.css";

const BASE_URL = "http://localhost:8080/MailBackend";

export default function Dashboard() {
  const [view, setView] = useState("inbox");
  const [mails, setMails] = useState([]);
  const [expandedId, setExpandedId] = useState(null); 
  const[user,setUser]=useState("");
  const [receiver, setReceiver] = useState("");
  const [subject, setSubject] = useState("");
  const [msg, setMsg] = useState("");
  const [sent, setSent] = useState([]);

  
 const fetchUser = async () => {
  try {
    const res = await fetch(`${BASE_URL}/user`, {
      credentials: "include"
    });

    if (res.status === 401) {
      window.location.href = "/";
      return;
    }

    const data = await res.json();
    setUser(data);
    console.log(data);

  } catch (err) {
    console.error("Error fetching user:", err);
  }
}; 

useEffect(() => {
  fetchUser();
}, []);
  const fetchInbox = async () => {
    const res = await fetch(`${BASE_URL}/inbox`, { credentials: "include" });
    const data = await res.json();
    setMails(data);
  };


  useEffect(() => {
    if (view === "inbox") fetchInbox();
  }, [view]);

  const toggleMail = async (mail) => {
    if (expandedId === mail.id) {
      setExpandedId(null); 
      return;
    }
    setExpandedId(mail.id);

    if (!mail.seen) {
      setMails((prev) =>
        prev.map((m) => (m.id === mail.id ? { ...m, seen: true } : m))
      );
      await fetch(`${BASE_URL}/read?id=${mail.id}`, { method: "PUT" });
    }
  };

  const sendMail = async () => {
    const res = await fetch(`${BASE_URL}/addMail`, {
      method: "POST",
      credentials: "include",
      headers: { "Content-Type": "application/json" },
      body: JSON.stringify({ receiver, subject, msg }),
    });
    if (res.ok) {
      alert("Mail sent");
      setReceiver(""); setSubject(""); setMsg("");
      setView("inbox");
      fetchInbox();
    }
  };

  useEffect(() => {
  if (view === "sent") {
    fetch(`${BASE_URL}/sent`, {
      method: "GET",
      credentials: "include"
    })
      .then(res => res.json())
      .then(data => setSent(data));
  }
}, [view]);

  const deleteMail = async (id) => {
    await fetch(`${BASE_URL}/delete?id=${id}`, { method: "DELETE" });
    setMails((prev) => prev.filter((m) => m.id !== id));
    if (expandedId === id) setExpandedId(null);
  };

  const logout = async () => {
    await fetch(`${BASE_URL}/logout`, { credentials: "include" });
    window.location.href = "/";
  };

  return (
    <div className="container">
      <div className="sidebar">
        <h3>Mail App</h3>
       
      <p>{user.name}</p>
      <p>{user.email}</p>
  
        <button onClick={() => setView("compose")}>Compose</button>
        <button onClick={() => setView("inbox")}>Inbox</button>
        <button onClick={() => setView("sent")}>Sent</button>
        <button onClick={logout}>Logout</button>
      </div>

      <div className="main">
        {view === "inbox" && (
          <div className="inbox-list">
            <h2>Inbox</h2>
            {mails.map((m) => (
              <div
                key={m.id}
                className={`mail-card ${m.seen ? "read" : "unread"} ${expandedId === m.id ? "expanded" : ""}`}
              >
               
                <div className="mail-header" onClick={() => toggleMail(m)}>

                  <div className="mail-meta">
                    <h3>{m.receiverName}</h3>
                    <h4>{m.subject}</h4>
                    {expandedId !== m.id && (
                      <p className="mail-preview">{m.msg.slice(0, 80)}…</p>
                    )}
                  </div>
                  <div className="mail-actions">
                    <button
                      className="btn btn-delete"
                      onClick={(e) => { e.stopPropagation(); deleteMail(m.id); }}
                    >
                      Delete
                    </button>
                    <span className="chevron">{expandedId === m.id ? "▲" : "▼"}</span>
                  </div>
                </div>

              
                {expandedId === m.id && (
                  <div className="mail-body">
                    <hr />
                    <p>{m.msg}</p>
                  </div>
                )}
              </div>
            ))}
          </div>
        )}

        {view === "compose" && (
          <div className="compose">
            <h2>Compose Mail</h2>
            <input placeholder="Receiver Mail" value={receiver} onChange={(e) => setReceiver(e.target.value)} />
            <input placeholder="Subject" value={subject} onChange={(e) => setSubject(e.target.value)} />
            <textarea placeholder="Message" value={msg} onChange={(e) => setMsg(e.target.value)} />
            <button className="send-btn" onClick={sendMail}>Send</button>
          </div>
        )}
       {view === "sent" && (
  <div className="inbox-list">
    <h2>Sent</h2>

    {sent.map((m) => (
      <div
        key={m.id}
        className={`mail-card ${expandedId === m.id ? "expanded" : ""}`}
      >
        <div className="mail-header" onClick={() => setExpandedId(expandedId === m.id ? null : m.id)}>

          <div className="mail-meta">
            <h3>{m.receiverName}</h3>
            <h4>{m.subject}</h4>

            {expandedId !== m.id && (
              <p className="mail-preview">{m.msg.slice(0, 80)}…</p>
            )}
          </div>

          <div className="mail-actions">
                    <button
                      className="btn btn-delete"
                      onClick={(e) => { e.stopPropagation(); deleteMail(m.id); }}
                    >
                      Delete
                    </button>
                    <span className="chevron">{expandedId === m.id ? "▲" : "▼"}</span>
                  </div>
        </div>

        {expandedId === m.id && (
          <div className="mail-body">
            <hr />
            <p>{m.msg}</p>
          </div>
        )}
      </div>
    ))}
  </div>
)}
      </div>
    </div>
  );
}