package org.formation.web;

import java.util.List;

import org.formation.model.Member;
import org.formation.model.MemberRepository;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;

import com.fasterxml.jackson.annotation.JsonView;

import jakarta.persistence.EntityNotFoundException;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/members")
@RequiredArgsConstructor
public class MemberResource {

	private final MemberRepository memberRepository;
	
	
	@GetMapping 
	@JsonView(MemberViews.Base.class)
	public List<Member> findMembers(@RequestParam(required = false) String q) {
		return q != null && !q.isBlank() 
				? memberRepository.findByNomContainsOrPrenomContainsAllIgnoreCase(q, q)
				: memberRepository.findAll();
	}
	
	@GetMapping(path = "/{id}")
	@JsonView(MemberViews.Full.class)
	public Member getMemberById(@PathVariable Long id) {
		return memberRepository.fullLoad(id).orElseThrow(() -> new EntityNotFoundException("No such entity : Member "+id));
	}
	
	@DeleteMapping(path = "/{id}")
	@ResponseStatus(HttpStatus.NO_CONTENT)
	public void deleteMemberById(Long id) {
		memberRepository.findById(id).orElseThrow(() -> new EntityNotFoundException("No such entity : Member "+id));
		memberRepository.deleteById(id);
	}
	@PostMapping
	@ResponseStatus(HttpStatus.CREATED)
	public Member createMember(@Valid @RequestBody Member member) {
		return memberRepository.save(member);
	}
	
	@PutMapping(path ="/{id}")
	Member replaceMember(@PathVariable long id, @RequestBody @Valid Member member) {
		memberRepository.findById(id).orElseThrow(() -> new EntityNotFoundException("No such entity : Member "+id));
		member.setId(id);
		
		return memberRepository.save(member);

	}
}
