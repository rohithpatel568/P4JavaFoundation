package com.dev.collectionsdemo;

public class DeptInt implements Department<Integer>{

	@Override
	public void deptId(Integer deptId) {
		System.out.println(deptId);
	}
	
	public static void main(String[] args) {
		DeptInt obj = new DeptInt();
		obj.deptId(2322);
	}

}
