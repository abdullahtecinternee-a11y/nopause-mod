package com.example.nopause;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.UUID;

/** Passes a "click now" signal between Minecraft windows on the same PC through a small file. */
public class RemoteClick {
	private final Path file = Path.of(System.getProperty("user.home"), ".nopause-click");
	private final String myId = UUID.randomUUID().toString();
	private String last = read();

	public void send() {
		try {
			Files.writeString(file, myId + " " + System.nanoTime());
		} catch (IOException e) {
			System.err.println("[nopause] could not send click: " + e);
		}
	}

	public boolean received() {
		String now = read();
		if (now.isEmpty() || now.equals(last)) return false;
		last = now;
		return !now.startsWith(myId);
	}

	private String read() {
		try {
			return Files.readString(file);
		} catch (IOException e) {
			return "";
		}
	}
}
