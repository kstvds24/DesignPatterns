package com.design.patterns;

public class BuilderDesignPatternForPojoClasses {
	private final String firstName;
	private final String lastName;
	private final int age;
	private final String id;

	private BuilderDesignPatternForPojoClasses(String firstName, String lastName, int age, String id) {
		this.firstName = firstName;
		this.lastName = lastName;
		this.age = age;
		this.id = id;
	}

	public String getFirstName() {
		return firstName;
	}

	public String getLastName() {
		return lastName;
	}

	public int getAge() {
		return age;
	}

	public String getId() {
		return id;
	}

	public static class Builder {
		private String firstName;
		private String lastName;
		private int age;
		private String id;

		public Builder firsttName(String firstName) {
			this.firstName = firstName;
			return this;
		}

		public Builder lastName(String lastName) {
			this.lastName = lastName;
			return this;
		}

		public Builder age(int age) {
			this.age = age;
			return this;
		}

		public Builder id(String id) {
			this.id = id;
			return this;
		}

		public BuilderDesignPatternForPojoClasses build() {
			return new BuilderDesignPatternForPojoClasses(firstName, lastName, age, id);
		}
	}

}
