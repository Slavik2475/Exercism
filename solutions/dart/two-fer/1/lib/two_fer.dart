String twoFer([String? name]) {
  // If name is null or empty, default to "you"
  return 'One for ${name ?? 'you'}, one for me.';
}

void main() {
  print(twoFer('Do-yun')); // Output: One for Do-yun, one for me.
  print(twoFer());         // Output: One for you, one for me.
}
