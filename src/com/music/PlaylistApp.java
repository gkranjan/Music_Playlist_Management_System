
package com.music;

import java.util.Scanner;

public class PlaylistApp {

	public static void main(String[] args) {

		Scanner sc = new Scanner(System.in);

		PlaylistService service = new PlaylistService();

		while (true) {

			System.out.println("\n===== MUSIC PLAYLIST MANAGEMENT =====");

			System.out.println("1. Add Song at Beginning");
			System.out.println("2. Add Song at End");
			System.out.println("3. Display Playlist");
			System.out.println("4. Play First Song");
			System.out.println("5. Play Last Song");
			System.out.println("6. Remove First Song");
			System.out.println("7. Remove Last Song");
			System.out.println("8. Search Song");
			System.out.println("9. Remove Song By ID");
			System.out.println("10. Exit");

			System.out.print("Enter your choice: ");

			int choice = sc.nextInt();

			switch (choice) {

			case 1:
			case 2:

				System.out.print("Enter Song ID: ");
				int id = sc.nextInt();

				sc.nextLine();

				System.out.print("Enter Song Name: ");
				String name = sc.nextLine();

				System.out.print("Enter Artist Name: ");
				String artist = sc.nextLine();

				Playlist song = new Playlist(id, name, artist);

				if (choice == 1) {
					service.addFirst(song);
				} else {
					service.addLast(song);
				}

				break;

			case 3:

				service.displaySongs();

				break;

			case 4:

				service.playFirstSong();

				break;

			case 5:

				service.playLastSong();

				break;

			case 6:

				service.removeFirstSong();

				break;

			case 7:

				service.removeLastSong();

				break;

			case 8:

				System.out.print("Enter Song ID: ");
				int searchId = sc.nextInt();

				service.searchSong(searchId);

				break;

			case 9:

				System.out.print("Enter Song ID: ");
				int deleteId = sc.nextInt();

				service.removeSongById(deleteId);

				break;

			case 10:

				System.out.println("Playlist application closed!");

				sc.close();

				return;

			default:

				System.out.println("Invalid choice!");
			}
		}
	}
}
