function parseTime(time) {
  const parts = time.split(":");
  let totalMinutes = 0;

  let hours = Number(parts[0]) * 60;
  let minutes = Number(parts[1]);

  totalMinutes += hours + minutes;

  return totalMinutes;
}

function overlaps(a, b) {
  if (a.day !== b.day) return false;

  return (a.start < b.end && a.end > b.start);
}

function conflictsWith(optionA, optionB) {
  for (const blockA of optionA.blocks) {
    for (const blockB of optionB.blocks) {
        if (overlaps(blockA, blockB)) {
            return true;
        }
    }
  }
  return false;
}

function load(text) {
  const activities = [];

  for (const line of text.split("\n")) {
    if (line.trim() === "") continue;
    const parts = line.split(",");

    let activity = activities.find(a => a.name === parts[0]);
    if (!activity) {
      activity = { name: parts[0], options: [] };
      activities.push(activity);
    }

    let option = activity.options.find(o => o.name === parts[1]);
    if (!option) {
      option = { name: parts[1], blocks: [] };
      activity.options.push(option);
    }

    option.blocks.push({ day: parts[2], start: parseTime(parts[3]), end: parseTime(parts[4]) });
  }
  return activities;
}

function fits(option, chosen) {
  for (const chosenOption of chosen) {
    if (conflictsWith(option, chosenOption)) {
        return false;
    }
  }
  return true;
}

function findSchedules(activities) {
  const schedules = [];

  function build(index, chosen) {
    if (index === activities.length) {
      schedules.push(chosen);
      return;
    }

    const activity = activities[index];
    for (const option of activity.options) {
      if (fits(option, chosen)) {
        build(index + 1, [...chosen, option]);
      }
    }
  }

  build(0, []);
  return schedules;
}

function latestEnd(schedule) {
    let latest = 0;

    for (const option of schedule) {
        for (const block of option.blocks) {
            if (block.end > latest) {
                latest = block.end;
            }
        }
    }
    return latest;
}

function blocksOn(schedule, day) {
    let result = [];
    for (const option of schedule) {
        for (const block of option.blocks) {
            if (block.day === day) {
                result.push(block);
            }
        }
    }
    return result;
}

function totalGap(schedule) {
    let total = 0;
    const days = ["Mon", "Tue", "Wed", "Thu", "Fri", "Sat", "Sun"];

    for (const day of days) {
        const blocks = blocksOn(schedule, day);
        blocks.sort((a, b) => a.start - b.start);
        for (let i = 0; i < blocks.length - 1; i++) {
            total += blocks[i + 1].start - blocks[i].end;
        }
    }
    return total;
}

function score(schedule, gapWeight, endWeight) {
    let total = 0;

    total += totalGap(schedule) * gapWeight;
    total += latestEnd(schedule) * endWeight;

    return total;
}

function formatTime(minutes) {
    const hours = Math.floor(minutes / 60);
    const mins = minutes % 60;
    return `${hours}:${mins.toString().padStart(2, '0')}`;
}

document.getElementById("go").addEventListener("click", () => {
  const activities = load(document.getElementById("input").value);
  const schedules = findSchedules(activities);
schedules.sort((s1, s2) => score(s1, 1, 1) - score(s2, 1, 1));

let result = "";
for (const schedule of schedules) {
  result += schedule.map(option => option.name).join(" ")
    + " | ends " + formatTime(latestEnd(schedule))
    + " | gaps " + totalGap(schedule) + " min\n";
}
  document.getElementById("output").textContent = result;
});
document.getElementById("add").addEventListener("click", () => {
  const activity = document.getElementById("activity").value;
  const option = document.getElementById("option").value;
  const start = document.getElementById("start").value;
  const end = document.getElementById("end").value;
  const input = document.getElementById("input");

  for (const box of document.querySelectorAll('input[name="day"]:checked')) {
    const day = box.value;
    input.value += `${activity},${option},${day},${start},${end}\n`;
  }
});