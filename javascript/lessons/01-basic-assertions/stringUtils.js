function reverse(str) {
  return str.split("").reverse().join("");
}

function isPalindrome(str) {
  const normalized = str.toLowerCase().replace(/[^a-z0-9]/g, "");
  return normalized === reverse(normalized);
}

function capitalize(str) {
  if (str.length === 0) return str;
  return str[0].toUpperCase() + str.slice(1);
}

function wordCount(str) {
  const trimmed = str.trim();
  if (trimmed.length === 0) return 0;
  return trimmed.split(/\s+/).length;
}

module.exports = { reverse, isPalindrome, capitalize, wordCount };
