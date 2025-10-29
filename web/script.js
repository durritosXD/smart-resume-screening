// Tab switching
function showTab(tabName) {
    // Hide all tabs
    document.querySelectorAll('.tab-content').forEach(tab => {
        tab.classList.remove('active');
    });
    document.querySelectorAll('.tab-btn').forEach(btn => {
        btn.classList.remove('active');
    });

    // Show selected tab
    document.getElementById(tabName + '-tab').classList.add('active');
    event.target.classList.add('active');
}

// Load existing job requirements
window.addEventListener('DOMContentLoaded', () => {
    loadJobRequirements();
});

// Handle resume form submission
document.getElementById('resumeForm').addEventListener('submit', async (e) => {
    e.preventDefault();
    
    const candidateName = document.getElementById('candidateName').value;
    const email = document.getElementById('email').value;
    const phone = document.getElementById('phone').value;
    const objective = document.getElementById('objective').value;
    const education = document.getElementById('education').value;
    const skills = document.getElementById('skills').value;
    const experience = document.getElementById('experience').value;
    const projects = document.getElementById('projects').value;

    // Format resume content
    const resumeContent = `${candidateName}
Email: ${email}
${phone ? 'Phone: ' + phone : ''}

${objective ? 'OBJECTIVE\n' + objective + '\n' : ''}
EDUCATION
${education}

SKILLS
${skills.split('\n').map(s => '- ' + s.trim()).join('\n')}

${experience ? 'EXPERIENCE\n' + experience + '\n' : ''}
${projects ? 'PROJECTS\n' + projects : ''}`;

    // Save to file
    const fileName = candidateName.toLowerCase().replace(/\s+/g, '_') + '.txt';
    
    try {
        await saveResume(fileName, resumeContent);
        showMessage('success', `Resume for ${candidateName} saved successfully!`);
        document.getElementById('resumeForm').reset();
    } catch (error) {
        showMessage('error', 'Error saving resume: ' + error.message);
    }
});

// Handle job requirements form submission
document.getElementById('jobForm').addEventListener('submit', async (e) => {
    e.preventDefault();
    
    const jobSkills = document.getElementById('jobSkills').value;
    
    try {
        await saveJobRequirements(jobSkills);
        showMessage('success', 'Job requirements saved successfully!');
    } catch (error) {
        showMessage('error', 'Error saving job requirements: ' + error.message);
    }
});

// Save resume to file
async function saveResume(fileName, content) {
    const response = await fetch('/api/save-resume', {
        method: 'POST',
        headers: {
            'Content-Type': 'application/json',
        },
        body: JSON.stringify({ fileName, content })
    });
    
    if (!response.ok) {
        throw new Error('Failed to save resume');
    }
    
    return response.json();
}

// Save job requirements
async function saveJobRequirements(skills) {
    const response = await fetch('/api/save-job-requirements', {
        method: 'POST',
        headers: {
            'Content-Type': 'application/json',
        },
        body: JSON.stringify({ skills })
    });
    
    if (!response.ok) {
        throw new Error('Failed to save job requirements');
    }
    
    return response.json();
}

// Load job requirements
async function loadJobRequirements() {
    try {
        const response = await fetch('/api/get-job-requirements');
        const data = await response.json();
        document.getElementById('jobSkills').value = data.skills || '';
    } catch (error) {
        console.error('Error loading job requirements:', error);
    }
}

// Run screening
async function runScreening() {
    const resultsDiv = document.getElementById('results');
    resultsDiv.innerHTML = '<p>Running screening...</p>';
    
    try {
        const response = await fetch('/api/run-screening');
        const data = await response.json();
        
        displayResults(data.results);
    } catch (error) {
        resultsDiv.innerHTML = '<p class="error-message" style="display:block;">Error running screening: ' + error.message + '</p>';
    }
}

// Display results
function displayResults(results) {
    const resultsDiv = document.getElementById('results');
    
    if (!results || results.length === 0) {
        resultsDiv.innerHTML = '<p>No resumes found. Add some resumes first!</p>';
        return;
    }
    
    let html = '<h3>Ranked Candidates</h3>';
    
    results.forEach((result, index) => {
        html += `
            <div class="result-item">
                <span class="rank-badge">Rank #${index + 1}</span>
                <h3>${result.fileName}</h3>
                <div class="score">Score: ${result.score}</div>
                <div class="skills">
                    <strong>Matched Skills:</strong><br>
                    ${result.matchedSkills.map(skill => `<span>${skill}</span>`).join('')}
                </div>
            </div>
        `;
    });
    
    resultsDiv.innerHTML = html;
}

// Show success/error messages
function showMessage(type, message) {
    const messageDiv = document.createElement('div');
    messageDiv.className = type === 'success' ? 'success-message' : 'error-message';
    messageDiv.style.display = 'block';
    messageDiv.textContent = message;
    
    const form = document.getElementById('resumeForm');
    form.parentNode.insertBefore(messageDiv, form);
    
    setTimeout(() => {
        messageDiv.remove();
    }, 5000);
}
