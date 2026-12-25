export default function App() {
  return (
    <main className="shell">
      <header className="topbar">
        <a className="brand" href="/" aria-label="DoorSlot home">DoorSlot<span>.</span></a>
        <span className="status">Early access</span>
      </header>
      <section className="hero" aria-labelledby="hero-title">
        <p className="eyebrow">PARCELS, ON YOUR SCHEDULE</p>
        <h1 id="hero-title">Your parcel.<br />Your time.<br /><span>Your doorstep.</span></h1>
        <p className="intro">
          A simpler way for apartment communities to receive, schedule and
          manage secure parcel handovers.
        </p>
        <div className="notice" role="status">
          <span className="notice-dot" />
          DoorSlot is being built. Resident and society dashboards are coming soon.
        </div>
      </section>
      <footer>Designed for smoother apartment living.</footer>
    </main>
  );
}
