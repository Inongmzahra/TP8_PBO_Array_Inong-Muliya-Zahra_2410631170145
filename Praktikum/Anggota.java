/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Praktikum;

/**
 *
 * @author inongmzahra
 */
public class Anggota {
    public String nama;
	public int id;
	
	public Anggota(String nama, int id) {
		this.nama=nama;
		this.id=id;
	}
	
	public void tampilkanDataAnggota() {
		System.out.println("Nama    : " + nama);
		System.out.println("ID      : " + id);
	}
}
