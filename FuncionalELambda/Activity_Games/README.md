1. Filter & Transform (filter + map)
Find all "Indie" games with a rating of 9.5 or higher. Collect only their titles into a List<String> and print them.
2. Custom Discount with Function<Game, Game>
Create a Function<Game, Game> lambda expression that applies a 20% discount to a game's price and returns a new Game instance (to keep data immutable). Use .map() to apply this discount to all "RPG" games and print the updated list.
3. Revenue Calculation (mapToDouble + sum)
Calculate the total price of all games that cost more than R$ 100.00. Store the result in a double variable and print it formatted to two decimal places.
4. Finding the Best Deal (min + Comparator + Optional)
Find the cheapest game in the catalog that has a rating greater than 9.0. Extract its title into a String variable (use .map(Game::getTitle).orElse("Not found")).
5. Grouping Data (Collectors.groupingBy)
Group all games by their genre into a Map<String, List<Game>>. Print each genre followed by the titles of the games in that category.
6. Bonus Challenge: Reusable Filter (Predicate<Game>)
Write a static helper method printFilteredGames(List<Game> list, Predicate<Game> criteria) that prints any game matching the passed criteria. Test it by passing a lambda expression for games that cost under R$ 80.00.