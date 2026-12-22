(function () {
  "use strict";

  const STORAGE_KEY = "dsass_1335_school_profile_v1";
  const DEFAULT_FB_URL = "https://www.facebook.com/DSASS1335?mibextid=ZbWKwLm";

  const DEFAULT_PROFILE = {
    schoolCode: "DSASS 1335",
    schoolName: "DSASS 1335",
    tagline: "Dedicated to Academic Excellence, Integrity & Holistic Growth",
    establishedYear: "",
    affiliationBoard: "",
    mediumOfInstruction: "",
    principalName: "",
    phone: "",
    email: "",
    address: "",
    officeHours: "Mon – Sat • Update exact timings in Edit Profile",
    facebookUrl: DEFAULT_FB_URL,
    aboutText:
      'Welcome to the simple website for DSASS 1335. Because public web access to the school\'s Facebook page is restricted, phone numbers, email addresses, and campus address fields are left blank rather than guessed. Click "Edit Profile" to paste verified details from facebook.com/DSASS1335 and save them in your browser.',
    missionText:
      "To nurture curious, confident, and compassionate learners through strong foundational academics, character building, and an encouraging school community.",
    visionText:
      "To empower every student with the knowledge, discipline, creativity, and life skills needed to thrive in higher education and serve society with integrity."
  };

  const FACILITIES = [
    { name: "Classrooms", category: "Academics", desc: "Ventilated, student-friendly classrooms organized for focused daily learning." },
    { name: "Science Labs", category: "Academics", desc: "Dedicated spaces for guided Physics, Chemistry, and Biology practicals." },
    { name: "Library & Reading", category: "Resources", desc: "Curated textbooks, reference volumes, periodicals, and storybooks." },
    { name: "Computer Lab", category: "Technology", desc: "Supervised digital literacy, office tools, and computing practice." },
    { name: "Sports & Games", category: "Wellness", desc: "Structured physical education, track events, and inter-house matches." },
    { name: "Campus Care", category: "Community", desc: "Attentive supervision, clean drinking water stations, and first-aid support." }
  ];

  const PROGRAMS = [
    {
      id: "primary",
      title: "Primary Wing",
      grades: "Grades 1 – 5",
      summary: "Builds strong literacy, numeracy, observation skills, and a genuine love for learning in a warm classroom setting.",
      areas: ["Languages", "Foundational Math", "Environmental Studies", "Art & Craft", "Reading Circle"]
    },
    {
      id: "middle",
      title: "Middle Wing",
      grades: "Grades 6 – 8",
      summary: "Encourages analytical thinking, collaborative projects, digital fluency, and guided exploration across core subjects.",
      areas: ["Core Sciences", "Mathematics", "Social Studies", "Computer Basics", "Debate & Speech"]
    },
    {
      id: "secondary",
      title: "Secondary Wing",
      grades: "Grades 9 – 10",
      summary: "Structured board-oriented preparation balanced with laboratory practicals, mentorship, and exam readiness.",
      areas: ["Physics & Chemistry", "Biology", "Advanced Math", "ICT / Computing", "Career Guidance"]
    },
    {
      id: "senior",
      title: "Senior Secondary",
      grades: "Grades 11 – 12",
      summary: "Focused academic pathways designed to prepare graduates for university study, competitive exams, and leadership.",
      areas: ["Science Stream", "Commerce Stream", "Humanities Stream", "Lab Practicals", "Mock Assessments"]
    }
  ];

  const GALLERY = [
    {
      title: "Main Campus Courtyard",
      subtitle: "Representative Illustration",
      src: "images/hero.jpg",
      desc: "Architectural concept image representing a welcoming campus environment. Replace with real school photos anytime."
    },
    {
      title: "Science Laboratory",
      subtitle: "Representative Illustration",
      src: "images/science_lab.jpg",
      desc: "Bright, well-equipped laboratory supporting hands-on experiments and inquiry-based learning."
    },
    {
      title: "School Library",
      subtitle: "Representative Illustration",
      src: "images/library.jpg",
      desc: "Calm reading hall encouraging independent study, research skills, and reading habits."
    },
    {
      title: "Sports Ground",
      subtitle: "Representative Illustration",
      src: "images/sports.jpg",
      desc: "Open athletic field promoting fitness, teamwork, resilience, and healthy competition."
    }
  ];

  const CLUBS = [
    "Science & Eco Club",
    "Debate & Literary Society",
    "Cultural & Arts Forum",
    "Sports & Athletics Squad",
    "Quiz & Knowledge Circle",
    "Community Service Wing"
  ];

  const CALENDAR = [
    { period: "Term I", title: "Admissions & Orientation", detail: "New session welcome, parent briefing, and baseline assessments." },
    { period: "Mid-Term", title: "Parent-Teacher Review", detail: "Progress consultations, project exhibitions, and showcases." },
    { period: "Annual", title: "Sports & Cultural Day", detail: "Track competitions, stage performances, and student awards." },
    { period: "Term II", title: "Final Assessments", detail: "Revision workshops, practical exams, and annual results." }
  ];

  const FAQS = [
    {
      q: "Why are phone, email, and address blank right now?",
      a: 'Facebook limits automated access to login-walled pages, so no contact details were invented. Click "Edit Profile" to enter the real details directly from facebook.com/DSASS1335.'
    },
    {
      q: "Are changes made in Edit Profile saved?",
      a: "Yes. Any details you enter are saved locally in this browser via localStorage so they stay visible whenever you reopen the page."
    },
    {
      q: "How do I send an inquiry if email isn't set yet?",
      a: 'Complete the Inquiry Form in the Contact section, then tap "Copy Message" or "Share" to paste it directly into Facebook Messenger or SMS.'
    },
    {
      q: "Are the campus photos real photos of DSASS 1335?",
      a: "No. The hero, lab, library, and sports photos are clearly labeled representative editorial artwork."
    }
  ];

  let profile = loadProfile();
  let activeProgramId = PROGRAMS[0].id;
  let toastTimer = null;

  function sanitizeHttpUrl(raw) {
    const trimmed = String(raw || "").trim();
    if (!trimmed) return DEFAULT_FB_URL;
    const candidate = /^https?:\/\//i.test(trimmed) ? trimmed : "https://" + trimmed;
    try {
      const parsed = new URL(candidate);
      if (parsed.protocol === "https:" || parsed.protocol === "http:") {
        return parsed.href;
      }
    } catch (_err) {
      // Fallback safely to official URL
    }
    return DEFAULT_FB_URL;
  }

  function deriveFacebookHandle(url) {
    try {
      const parsed = new URL(url);
      const path = parsed.pathname.replace(/\/+$/, "");
      return (parsed.hostname.replace(/^www\./i, "") + path) || "facebook.com/DSASS1335";
    } catch (_err) {
      return "facebook.com/DSASS1335";
    }
  }

  function loadProfile() {
    try {
      const raw = window.localStorage.getItem(STORAGE_KEY);
      if (!raw) return Object.assign({}, DEFAULT_PROFILE);
      const parsed = JSON.parse(raw);
      if (!parsed || typeof parsed !== "object") return Object.assign({}, DEFAULT_PROFILE);
      return Object.assign({}, DEFAULT_PROFILE, {
        schoolCode: String(parsed.schoolCode || DEFAULT_PROFILE.schoolCode).trim() || DEFAULT_PROFILE.schoolCode,
        schoolName: String(parsed.schoolName || DEFAULT_PROFILE.schoolName).trim() || DEFAULT_PROFILE.schoolName,
        tagline: String(parsed.tagline ?? DEFAULT_PROFILE.tagline).trim(),
        establishedYear: String(parsed.establishedYear || "").trim(),
        affiliationBoard: String(parsed.affiliationBoard || "").trim(),
        mediumOfInstruction: String(parsed.mediumOfInstruction || "").trim(),
        principalName: String(parsed.principalName || "").trim(),
        phone: String(parsed.phone || "").trim(),
        email: String(parsed.email || "").trim(),
        address: String(parsed.address || "").trim(),
        officeHours: String(parsed.officeHours || DEFAULT_PROFILE.officeHours).trim() || DEFAULT_PROFILE.officeHours,
        facebookUrl: sanitizeHttpUrl(parsed.facebookUrl || DEFAULT_FB_URL),
        aboutText: String(parsed.aboutText || DEFAULT_PROFILE.aboutText).trim() || DEFAULT_PROFILE.aboutText,
        missionText: String(parsed.missionText || DEFAULT_PROFILE.missionText).trim() || DEFAULT_PROFILE.missionText,
        visionText: String(parsed.visionText || DEFAULT_PROFILE.visionText).trim() || DEFAULT_PROFILE.visionText
      });
    } catch (_err) {
      return Object.assign({}, DEFAULT_PROFILE);
    }
  }

  function saveProfile(nextProfile) {
    profile = nextProfile;
    try {
      window.localStorage.setItem(STORAGE_KEY, JSON.stringify(profile));
    } catch (_err) {
      // Ignore storage quota errors in private browsing
    }
    renderProfile();
  }

  function showToast(message) {
    const el = document.getElementById("toast");
    if (!el) return;
    el.textContent = message;
    el.hidden = false;
    if (toastTimer) clearTimeout(toastTimer);
    toastTimer = setTimeout(() => {
      el.hidden = true;
    }, 2800);
  }

  function setFactValue(id, value, placeholder) {
    const el = document.getElementById(id);
    if (!el) return;
    if (value) {
      el.textContent = value;
      el.classList.remove("is-empty");
    } else {
      el.textContent = placeholder;
      el.classList.add("is-empty");
    }
  }

  function renderProfile() {
    const handle = deriveFacebookHandle(profile.facebookUrl);
    const dataMap = Object.assign({}, profile, { facebookHandle: handle });
    document.querySelectorAll("[data-bind]").forEach((node) => {
      const key = node.getAttribute("data-bind");
      if (key && Object.prototype.hasOwnProperty.call(dataMap, key)) {
        node.textContent = dataMap[key];
      }
    });

    document.title = profile.schoolName + " — School Profile & Contact";

    const metaParts = [];
    if (profile.establishedYear) metaParts.push("Est. " + profile.establishedYear);
    if (profile.affiliationBoard) metaParts.push(profile.affiliationBoard);
    document.getElementById("hero-meta").textContent =
      metaParts.length > 0 ? metaParts.join(" • ") : "Official School Profile & Contact Directory";

    document.getElementById("pill-medium").textContent = profile.mediumOfInstruction || "Update Medium";
    document.getElementById("pill-board").textContent = profile.affiliationBoard || "Update Board";

    setFactValue("fact-established", profile.establishedYear, "Add from Facebook page");
    setFactValue("fact-board", profile.affiliationBoard, "Add from Facebook page");
    setFactValue("fact-medium", profile.mediumOfInstruction, "Add from Facebook page");
    setFactValue("fact-principal", profile.principalName, "Add from Facebook page");
    setFactValue("fact-address", profile.address, "Add from Facebook page");

    setFactValue("contact-phone", profile.phone, "Not added yet — click Update Info");
    setFactValue("contact-email", profile.email, "Not added yet — click Update Info");
    setFactValue("contact-address", profile.address, "Not added yet — click Update Info");

    ["hero-fb-link", "quick-fb", "contact-fb-link", "footer-fb-link"].forEach((id) => {
      const link = document.getElementById(id);
      if (link) link.href = profile.facebookUrl;
    });

    const isComplete = Boolean(
      profile.establishedYear &&
      profile.affiliationBoard &&
      profile.principalName &&
      profile.phone &&
      profile.email &&
      profile.address
    );
    document.getElementById("setup-notice").hidden = isComplete;

    const primaryInqBtn = document.getElementById("btn-inq-primary");
    if (primaryInqBtn) {
      primaryInqBtn.textContent = profile.email ? "Send via Email" : "Copy Message";
    }
  }

  function renderStaticSections() {
    // Facilities
    const facGrid = document.getElementById("facilities-grid");
    facGrid.textContent = "";
    FACILITIES.forEach((item) => {
      const card = document.createElement("article");
      card.className = "facility-card";
      const cat = document.createElement("span");
      cat.className = "facility-cat";
      cat.textContent = item.category;
      const title = document.createElement("h4");
      title.textContent = item.name;
      const desc = document.createElement("p");
      desc.textContent = item.desc;
      card.append(cat, title, desc);
      facGrid.appendChild(card);
    });

    // Clubs
    const clubsList = document.getElementById("clubs-list");
    clubsList.textContent = "";
    CLUBS.forEach((name) => {
      const chip = document.createElement("span");
      chip.className = "pill pill-navy";
      chip.textContent = name;
      clubsList.appendChild(chip);
    });

    // Calendar
    const calList = document.getElementById("calendar-list");
    calList.textContent = "";
    CALENDAR.forEach((item) => {
      const li = document.createElement("li");
      li.className = "calendar-item";
      const badge = document.createElement("span");
      badge.className = "calendar-badge";
      badge.textContent = item.period;
      const body = document.createElement("div");
      const title = document.createElement("strong");
      title.textContent = item.title;
      const desc = document.createElement("p");
      desc.textContent = item.detail;
      body.append(title, desc);
      li.append(badge, body);
      calList.appendChild(li);
    });

    // Gallery
    const galleryGrid = document.getElementById("gallery-grid");
    galleryGrid.textContent = "";
    GALLERY.forEach((item) => {
      const btn = document.createElement("button");
      btn.type = "button";
      btn.className = "gallery-tile";
      const img = document.createElement("img");
      img.src = item.src;
      img.alt = item.title;
      img.loading = "lazy";
      const body = document.createElement("div");
      body.className = "gallery-tile-body";
      const title = document.createElement("strong");
      title.textContent = item.title;
      const sub = document.createElement("span");
      sub.textContent = item.subtitle;
      body.append(title, sub);
      btn.append(img, body);
      btn.addEventListener("click", () => openGalleryModal(item));
      galleryGrid.appendChild(btn);
    });

    // FAQs
    const faqList = document.getElementById("faq-list");
    faqList.textContent = "";
    FAQS.forEach((faq, index) => {
      const wrap = document.createElement("div");
      wrap.className = "faq-item";
      const trigger = document.createElement("button");
      trigger.type = "button";
      trigger.className = "faq-trigger";
      trigger.setAttribute("aria-expanded", index === 0 ? "true" : "false");
      const qSpan = document.createElement("span");
      qSpan.textContent = faq.q;
      const sign = document.createElement("span");
      sign.textContent = index === 0 ? "−" : "+";
      sign.setAttribute("aria-hidden", "true");
      trigger.append(qSpan, sign);

      const ans = document.createElement("p");
      ans.className = "faq-answer";
      ans.textContent = faq.a;
      ans.hidden = index !== 0;

      trigger.addEventListener("click", () => {
        const willOpen = ans.hidden;
        ans.hidden = !willOpen;
        trigger.setAttribute("aria-expanded", willOpen ? "true" : "false");
        sign.textContent = willOpen ? "−" : "+";
      });

      wrap.append(trigger, ans);
      faqList.appendChild(wrap);
    });

    renderPrograms();
  }

  function renderPrograms() {
    const tabsRow = document.getElementById("program-tabs");
    const detail = document.getElementById("program-detail");
    tabsRow.textContent = "";

    PROGRAMS.forEach((prog) => {
      const btn = document.createElement("button");
      btn.type = "button";
      btn.className = "tab-btn";
      btn.setAttribute("role", "tab");
      btn.setAttribute("aria-selected", prog.id === activeProgramId ? "true" : "false");
      btn.textContent = prog.title;
      btn.addEventListener("click", () => {
        activeProgramId = prog.id;
        renderPrograms();
      });
      tabsRow.appendChild(btn);
    });

    const selected = PROGRAMS.find((p) => p.id === activeProgramId) || PROGRAMS[0];
    detail.textContent = "";
    const head = document.createElement("div");
    head.className = "program-card-head";
    const h3 = document.createElement("h3");
    h3.textContent = selected.title;
    const pill = document.createElement("span");
    pill.className = "pill pill-gold";
    pill.textContent = selected.grades;
    head.append(h3, pill);

    const summary = document.createElement("p");
    summary.textContent = selected.summary;

    const focusTitle = document.createElement("div");
    focusTitle.className = "program-focus-title";
    focusTitle.textContent = "Key Focus Areas";

    const chips = document.createElement("div");
    chips.className = "chip-wrap";
    selected.areas.forEach((area) => {
      const chip = document.createElement("span");
      chip.className = "pill pill-forest";
      chip.textContent = area;
      chips.appendChild(chip);
    });

    detail.append(head, summary, focusTitle, chips);
  }

  function triggerCall() {
    const digits = profile.phone.replace(/[^\d+]/g, "");
    if (!digits) {
      showToast("Add the school phone number in Edit Profile first.");
      openEditModal();
      return;
    }
    window.location.href = "tel:" + digits;
  }

  function triggerEmail(subject, body) {
    if (!profile.email) {
      showToast("Add the school email address in Edit Profile first.");
      openEditModal();
      return;
    }
    const url =
      "mailto:" +
      encodeURIComponent(profile.email) +
      "?subject=" +
      encodeURIComponent(subject || ("Inquiry — " + profile.schoolName)) +
      "&body=" +
      encodeURIComponent(body || "");
    window.location.href = url;
  }

  function triggerMap() {
    if (!profile.address) {
      showToast("Add the campus address in Edit Profile first.");
      openEditModal();
      return;
    }
    const query = encodeURIComponent(profile.schoolName + ", " + profile.address);
    window.open("https://www.google.com/maps/search/?api=1&query=" + query, "_blank", "noopener,noreferrer");
  }

  async function copyText(text, successMsg) {
    try {
      if (navigator.clipboard && navigator.clipboard.writeText) {
        await navigator.clipboard.writeText(text);
      } else {
        const temp = document.createElement("textarea");
        temp.value = text;
        temp.setAttribute("readonly", "");
        temp.style.position = "fixed";
        temp.style.opacity = "0";
        document.body.appendChild(temp);
        temp.select();
        document.execCommand("copy");
        document.body.removeChild(temp);
      }
      showToast(successMsg);
    } catch (_err) {
      showToast("Could not copy automatically.");
    }
  }

  function validateInquiry() {
    const name = document.getElementById("inq-name").value.trim();
    const contact = document.getElementById("inq-contact").value.trim();
    const type = document.getElementById("inq-type").value;
    const grade = document.getElementById("inq-grade").value;
    const message = document.getElementById("inq-message").value.trim();

    const nameErr = name.length < 2 ? "Please enter your full name." : "";
    const contactErr = contact.length < 5 ? "Enter a valid phone number or email." : "";
    const msgErr = message.length < 10 ? "Please write a short inquiry (min. 10 characters)." : "";

    document.getElementById("err-name").textContent = nameErr;
    document.getElementById("err-contact").textContent = contactErr;
    document.getElementById("err-message").textContent = msgErr;

    if (nameErr || contactErr || msgErr) return null;

    return {
      subject: type + " Inquiry — " + profile.schoolName,
      body:
        "Inquiry for " + profile.schoolName + " (" + profile.schoolCode + ")\n" +
        "--------------------------------\n" +
        "Topic: " + type + "\n" +
        "Class / Wing: " + grade + "\n" +
        "Name: " + name + "\n" +
        "Contact: " + contact + "\n\n" +
        "Message:\n" + message
    };
  }

  // Modals
  function openEditModal() {
    document.getElementById("ed-name").value = profile.schoolName;
    document.getElementById("ed-code").value = profile.schoolCode;
    document.getElementById("ed-tagline").value = profile.tagline;
    document.getElementById("ed-year").value = profile.establishedYear;
    document.getElementById("ed-board").value = profile.affiliationBoard;
    document.getElementById("ed-medium").value = profile.mediumOfInstruction;
    document.getElementById("ed-principal").value = profile.principalName;
    document.getElementById("ed-phone").value = profile.phone;
    document.getElementById("ed-email").value = profile.email;
    document.getElementById("ed-address").value = profile.address;
    document.getElementById("ed-hours").value = profile.officeHours;
    document.getElementById("ed-fb").value = profile.facebookUrl;
    document.getElementById("ed-about").value = profile.aboutText;
    document.getElementById("ed-mission").value = profile.missionText;
    document.getElementById("ed-vision").value = profile.visionText;
    document.getElementById("edit-modal").hidden = false;
    closeMobileNav();
  }

  function closeEditModal() {
    document.getElementById("edit-modal").hidden = true;
  }

  function openGalleryModal(item) {
    document.getElementById("gallery-modal-img").src = item.src;
    document.getElementById("gallery-modal-img").alt = item.title;
    document.getElementById("gallery-modal-title").textContent = item.title;
    document.getElementById("gallery-modal-sub").textContent = item.subtitle;
    document.getElementById("gallery-modal-desc").textContent = item.desc;
    document.getElementById("gallery-modal").hidden = false;
  }

  function closeGalleryModal() {
    document.getElementById("gallery-modal").hidden = true;
  }

  function closeMobileNav() {
    const nav = document.getElementById("mobile-nav");
    const toggle = document.getElementById("btn-menu-toggle");
    if (nav && toggle) {
      nav.hidden = true;
      toggle.setAttribute("aria-expanded", "false");
    }
  }

  function bindEvents() {
    // Mobile nav toggle
    const menuToggle = document.getElementById("btn-menu-toggle");
    const mobileNav = document.getElementById("mobile-nav");
    menuToggle.addEventListener("click", () => {
      const open = mobileNav.hidden;
      mobileNav.hidden = !open;
      menuToggle.setAttribute("aria-expanded", open ? "true" : "false");
    });
    mobileNav.querySelectorAll("a").forEach((link) => link.addEventListener("click", closeMobileNav));

    // Edit triggers
    ["btn-open-edit-header", "btn-open-edit-mobile", "btn-open-edit-notice", "btn-open-edit-profile", "btn-open-edit-contact"].forEach((id) => {
      document.getElementById(id).addEventListener("click", openEditModal);
    });
    document.getElementById("btn-close-edit").addEventListener("click", closeEditModal);
    document.getElementById("btn-cancel-edit").addEventListener("click", closeEditModal);
    document.getElementById("edit-modal").addEventListener("click", (e) => {
      if (e.target.id === "edit-modal") closeEditModal();
    });

    document.getElementById("btn-reset-profile").addEventListener("click", () => {
      saveProfile(Object.assign({}, DEFAULT_PROFILE));
      closeEditModal();
      showToast("Profile reset to defaults.");
    });

    document.getElementById("edit-form").addEventListener("submit", (e) => {
      e.preventDefault();
      saveProfile({
        schoolName: document.getElementById("ed-name").value.trim() || DEFAULT_PROFILE.schoolName,
        schoolCode: document.getElementById("ed-code").value.trim() || DEFAULT_PROFILE.schoolCode,
        tagline: document.getElementById("ed-tagline").value.trim(),
        establishedYear: document.getElementById("ed-year").value.trim(),
        affiliationBoard: document.getElementById("ed-board").value.trim(),
        mediumOfInstruction: document.getElementById("ed-medium").value.trim(),
        principalName: document.getElementById("ed-principal").value.trim(),
        phone: document.getElementById("ed-phone").value.trim(),
        email: document.getElementById("ed-email").value.trim(),
        address: document.getElementById("ed-address").value.trim(),
        officeHours: document.getElementById("ed-hours").value.trim() || DEFAULT_PROFILE.officeHours,
        facebookUrl: sanitizeHttpUrl(document.getElementById("ed-fb").value),
        aboutText: document.getElementById("ed-about").value.trim() || DEFAULT_PROFILE.aboutText,
        missionText: document.getElementById("ed-mission").value.trim() || DEFAULT_PROFILE.missionText,
        visionText: document.getElementById("ed-vision").value.trim() || DEFAULT_PROFILE.visionText
      });
      closeEditModal();
      showToast("School profile saved in this browser.");
    });

    // Gallery modal close
    document.getElementById("btn-close-gallery").addEventListener("click", closeGalleryModal);
    document.getElementById("gallery-modal").addEventListener("click", (e) => {
      if (e.target.id === "gallery-modal") closeGalleryModal();
    });

    document.addEventListener("keydown", (e) => {
      if (e.key === "Escape") {
        closeEditModal();
        closeGalleryModal();
        closeMobileNav();
      }
    });

    // Direct contact buttons
    document.getElementById("quick-call").addEventListener("click", triggerCall);
    document.getElementById("quick-email").addEventListener("click", () => triggerEmail());
    document.getElementById("quick-map").addEventListener("click", triggerMap);
    document.getElementById("dir-call").addEventListener("click", triggerCall);
    document.getElementById("dir-email").addEventListener("click", () => triggerEmail());
    document.getElementById("dir-map").addEventListener("click", triggerMap);

    document.getElementById("btn-copy-fb").addEventListener("click", () => {
      copyText(profile.facebookUrl, "Facebook link copied.");
    });

    // Inquiry actions
    document.getElementById("btn-inq-primary").addEventListener("click", () => {
      const payload = validateInquiry();
      if (!payload) return;
      if (profile.email) {
        triggerEmail(payload.subject, payload.body);
      } else {
        copyText(payload.body, "Inquiry copied — paste it into Facebook Messenger or SMS.");
      }
    });

    document.getElementById("btn-inq-share").addEventListener("click", async () => {
      const payload = validateInquiry();
      if (!payload) return;
      if (navigator.share) {
        try {
          await navigator.share({ title: payload.subject, text: payload.body });
        } catch (_err) {
          // User canceled share sheet
        }
      } else {
        copyText(payload.body, "Inquiry copied — share it in Messenger or SMS.");
      }
    });

    document.getElementById("btn-inq-clear").addEventListener("click", () => {
      document.getElementById("inquiry-form").reset();
      ["err-name", "err-contact", "err-message"].forEach((id) => {
        document.getElementById(id).textContent = "";
      });
      showToast("Inquiry form cleared.");
    });
  }

  renderStaticSections();
  renderProfile();
  bindEvents();
})();
